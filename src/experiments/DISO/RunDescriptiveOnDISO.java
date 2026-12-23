
/*This experiment takes the DISO ontologies and provides descriptive statistics about their composition and quality */


package DISO;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.model.parameters.Imports;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import uk.ac.city.kg.validation.RunConstraintValidator;
import uk.ac.city.kg.validation.generic.OntologyStatisticsCollector;

public class RunDescriptiveOnDISO implements ExperimentListInterface{
	public Map<String,JsonNode> experimentSet;
	
	public RunDescriptiveOnDISO(){
		experimentSet = new HashMap<String,JsonNode>();
	}
	
    @Override
    public void readExperimentList(String experimentPath) {
        File jsonConfig = new File(experimentPath);
        try {
            if (jsonConfig.exists() == false) {
                System.out.println("Couldn't find config JSON file at " + experimentPath);
                return;
            } else {

               // System.out.println("Found config JSON file at " + experimentPath);
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode rootNode = objectMapper.readTree(jsonConfig);

                if (rootNode.isObject()) {
                    Iterator<String> fieldNames = rootNode.fieldNames();
                    while (fieldNames.hasNext()) {
                        String experimentName = fieldNames.next();
                        JsonNode innerNode = rootNode.get(experimentName);

                        if (innerNode.isObject())
                            this.experimentSet.put(experimentName, innerNode);

                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public HashMap<String, String> readExperimentConfigs(JsonNode experimentConfig) {
        HashMap<String,String> singleExperimentConfig = new HashMap<String,String>();
        String ontoName = null;
        String ontoPath = null;
        String ontoClass = null;

        if(!experimentConfig.isObject()) {
			System.out.println("Incorrect json element, existing with null");
			
		}else {
			ontoName = experimentConfig.path("onto_name").asText();
			ontoPath   = experimentConfig.path("onto_path").asText();
	        ontoClass   = experimentConfig.path("onto_class").asText();
	        
			singleExperimentConfig.put("onto_name", ontoName);
			singleExperimentConfig.put("onto_path", ontoPath);
			singleExperimentConfig.put("onto_class", ontoClass);

        }

        return singleExperimentConfig;
    }

    public void printExperimentList() {
		System.out.println("There are " + this.experimentSet.size() + " experiments in the list:\n");
		Integer countExp = 0;
		for(String expKey:this.experimentSet.keySet()) {
			countExp++;
			System.out.println(countExp.toString() + ": " + expKey);
		}
	}

    public void runDescriptiveAnalysis(HashMap<String,String> singleExperimentConfig){
        OWLOntologyManager ontoManager= OWLManager.createOWLOntologyManager();
        OntologyStatisticsCollector collectStats = new OntologyStatisticsCollector();
            OWLOntology inputOnto;
            try{
                //TODO Should I ignore ontology imports? Create method that does that
		        inputOnto = ontoManager.loadOntologyFromOntologyDocument(new File(singleExperimentConfig.get("onto_path")));
            }catch (Exception e){
                e.printStackTrace();
                inputOnto = null;
            }
        
        if (inputOnto != null) {
        System.out.println("\n\nLet's describe " + inputOnto.getOntologyID());
        }
        else {
            System.out.println("No ontology found for experiment " + singleExperimentConfig.get("onto_name") + "\n Skipping \n");
            return;
        }
        HashMap<String,String> collectCounts = collectStats.collectSubSetStastitics(inputOnto);
        //for(String metric:collectCounts.keySet()){
          //  System.out.println(metric + "\t" + collectCounts.get(metric));
       // }

        HashMap<String,String> axiomTypeCounts = collectStats.collectAxiomTypes(inputOnto);
        //for(String type:axiomTypeCounts.keySet()){
         //   String count = axiomTypeCounts.get(type);
        //    if (Integer.valueOf(count)>0){
        //    System.out.println(type + "\t" + count);
         //   }
        //}
    }
    
    public String runAxiomValidation(HashMap<String,String> singleExperimentConfig){
        OWLOntologyManager ontoManager= OWLManager.createOWLOntologyManager();
        OWLOntology inputOnto;
        String datalog_rules_text;
        try{
            //TODO Should I ignore ontology imports? Create method that does that
            inputOnto = ontoManager.loadOntologyFromOntologyDocument(new File(singleExperimentConfig.get("onto_path")));
        }catch (Exception e){
            e.printStackTrace();
            inputOnto = null;
        }

        if (inputOnto != null) {
            System.out.println("\n\nLet's validate " + inputOnto.getOntologyID());
        } else {
            System.out.println("No ontology found for experiment " + singleExperimentConfig.get("onto_name") + "\n Skipping \n");
            return null;
        }
        
        try{
            RunConstraintValidator validator_test = new RunConstraintValidator(inputOnto);
    	    datalog_rules_text = validator_test.runDataConstraintValidation();
            }catch(Exception e){
                e.printStackTrace();
                return null;
            }
        return datalog_rules_text;

    }

    public void printDescriptiveAnalysisToFile(String outPath){

        
    }

    public void printDatalogToFile(String datalog_rules, String outputPath) throws IOException{
        FileWriter writer = new FileWriter(outputPath, false);
        writer.write(datalog_rules);
        writer.close();


    }
    public static void main(String[] args) {
        RunDescriptiveOnDISO exp = new RunDescriptiveOnDISO();
        String configPath = "/home/valentina/git-repos/data-repos/test_diso_out/mini_sample.json";
        exp.readExperimentList(configPath);
        //TODO use ordered Map to collect experiments from JSON
        exp.printExperimentList();

        for(String experiment:exp.experimentSet.keySet()){
            JsonNode singleExperiment = exp.experimentSet.get(experiment);
            HashMap<String,String> singleExperimentConfig = exp.readExperimentConfigs(singleExperiment);
            String onto_name = singleExperimentConfig.get("onto_name") ;
            exp.runDescriptiveAnalysis(singleExperimentConfig);
            String outPath = "/home/valentina/git-repos/data-repos/test_diso_out/mini_diso/" + experiment +"_" + onto_name + "description.txt";
            exp.printDescriptiveAnalysisToFile(outPath);


            String datalog = exp.runAxiomValidation(singleExperimentConfig);
            
            String outPath2 = "/home/valentina/git-repos/data-repos/test_diso_out/mini_diso/" + experiment +"_" + onto_name + "_datalogrules.txt";
            try{
            exp.printDatalogToFile(datalog, outPath2);
            }catch( Exception e){e.printStackTrace();}
        }
    }
   
    
}
