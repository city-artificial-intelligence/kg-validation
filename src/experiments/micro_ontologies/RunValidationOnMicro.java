package micro_ontologies;

import java.util.HashMap;

import com.fasterxml.jackson.databind.JsonNode;

import DISO.RunDescriptiveOnDISO;

public class RunValidationOnMicro {





    public static void main(String[] args) {


        RunDescriptiveOnDISO exp = new RunDescriptiveOnDISO();
        // load experiment
        String expConfigPath = "/home/valentina/git-repos/kg-validation-repos/kg-validation/src/experiments/micro_ontologies/experiment_config.json";
        exp.readExperimentList(expConfigPath);
        exp.printExperimentList();
        // run stats
        for(String experiment:exp.experimentSet.keySet()){
            JsonNode singleExperiment = exp.experimentSet.get(experiment);
            HashMap<String,String> singleExperimentConfig = exp.readExperimentConfigs(singleExperiment);
            String onto_name = singleExperimentConfig.get("onto_name") ;
            exp.runDescriptiveAnalysis(singleExperimentConfig);
            String outPath = "/home/valentina/git-repos/data-repos/micro_onto/" + experiment +"_" + onto_name + "description.txt";
            exp.printDescriptiveAnalysisToFile(outPath);


            String datalog = exp.runAxiomValidation(singleExperimentConfig);
            
            String outPath2 = "/home/valentina/git-repos/data-repos/micro_onto/" + experiment +"_" + onto_name + "_datalogrules.txt";
            try{
            exp.printDatalogToFile(datalog, outPath2);
            }catch( Exception e){e.printStackTrace();}
        }

        // separate tbox, abox

        //call RDFox
    }
    
}
