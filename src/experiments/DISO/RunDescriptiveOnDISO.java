
/*This experiment takes the DISO ontologies and provides descriptive statistics about their composition and quality */


package DISO;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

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

    public static void main(String[] args) {
        RunDescriptiveOnDISO exp = new RunDescriptiveOnDISO();
        String configPath = "/home/valentina/git-repos/data-repos/test_diso_out/sample.json";
        exp.readExperimentList(configPath);
        exp.printExperimentList();
        
        
    }
   
    
}
