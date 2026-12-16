package sampleDatasets;

import java.io.File;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLOntology;

import uk.ac.city.kg.validation.RunConstraintValidator;

public class RunValidationOnLUBMDataset {

    public static void main(String[] args) throws Exception{



        //String inputOnto = "/home/valentina/Data/protege_ontologies/koala.owl";
        String inputOnto = "/home/valentina/Data/KG-Validation/LUBM/univ-bench.owl";
        OWLOntology onto = OWLManager.createOWLOntologyManager().
		loadOntologyFromOntologyDocument(new File(inputOnto));
    	RunConstraintValidator validator_test = new RunConstraintValidator(onto);
    	
    	validator_test.performDataConstraintValidation();
    }

    
}
