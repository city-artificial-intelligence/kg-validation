
/*
 * Author:ernesto (2026)
 */
package uk.ac.city.kg.validation;


import java.nio.file.FileSystems;
import java.io.File;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import uk.ac.city.kg.validation.clause.RuleHelperExtended;
import uk.ac.city.kg.validation.rdfox.ConstraintCreatorForRDFox;
import uk.ac.city.kg.validation.utils.Utility;

/**
 * Test class to see the generated datalog clauses for the selected constraints
 */
public class TestConstraintValidator extends ConstraintValidator{
	protected ConstraintCreatorForRDFox constraint_creator;

	public TestConstraintValidator(OWLOntology ontology) throws OWLOntologyCreationException {		
		// TODO Auto-generated constructor stub
		super(ontology);
	}

	@Override
	public void performDataConstraintValidation() throws Exception {
				
		String text_constraint_rules = RuleHelperExtended.getTextAndPrefixes(constraint_creator.getDataConstraintsClauses());
		Utility.println(text_constraint_rules);
		
		
	}

	@Override
	protected void setConstraintCreator() {
		constraint_creator = new ConstraintCreatorForRDFox();
		
		
	}

	@Override
	public void printStatistics() {
		// TODO Auto-generated method stub
		
	}
	
	
    public static void main(String[] args) throws Exception {
    	
    	 String userDirectory = FileSystems.getDefault()
 	            .getPath("")
 	           .toAbsolutePath()
 	            .toString();	        
    	 System.out.println(userDirectory);
    	
    	OWLOntology onto = OWLManager.createOWLOntologyManager().loadOntologyFromOntologyDocument(new File(userDirectory + "/data/projection/testVQS02_top-bottom-propagation.owl"));
    	System.out.println("I'm here");
    	TestConstraintValidator validator_test = new TestConstraintValidator(onto);
    	System.out.println("I am past the test function");
    	validator_test.performDataConstraintValidation();
    	System.out.println("I am fully validated");
    	
    }


}
