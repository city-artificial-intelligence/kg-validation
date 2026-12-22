package uk.ac.city.kg.validation;


import java.nio.file.FileSystems;
import java.util.Collection;
import java.util.Set;
import java.io.File;

import org.semanticweb.HermiT.model.DLClause;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import uk.ac.city.kg.validation.clause.RuleHelperExtended;
import uk.ac.city.kg.validation.rdfox.ConstraintCreatorForRDFox;
import uk.ac.city.kg.validation.utils.Utility;

/**
 * Test class to see the generated datalog clauses for the selected constraints
 */
public class RunConstraintValidator extends ConstraintValidator{

	public RunConstraintValidator(OWLOntology ontology) throws OWLOntologyCreationException {		
		// TODO Auto-generated constructor stub
		super(ontology);
	}

	@Override
	public void performDataConstraintValidation() throws Exception {
				
		String text_constraint_rules = RuleHelperExtended.getTextAndPrefixes(constraint_creator.getDataConstraintsClauses());
		Utility.println(text_constraint_rules);
		
		
	}

	public String runDataConstraintValidation() throws Exception{
		Collection<DLClause> datalog_clauses =  constraint_creator.getDataConstraintsClauses();
		String text_constraint_rules = RuleHelperExtended.getTextAndPrefixes(datalog_clauses);
		//Utility.println(text_constraint_rules);
		//TODO return the datalog_clauses, and then decide what to do with them?
		return text_constraint_rules;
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
		//String inputOnto = "/home/valentina/Data/protege_ontologies/koala.owl";
		String inputOnto = "/home/valentina/git-repos/data-repos/diso_onto_only/agentic/owl-s.ttl";
    	
    	 String userDirectory = FileSystems.getDefault()
 	            .getPath("")
 	           .toAbsolutePath()
 	            .toString();	        
    	 System.out.println(userDirectory);
    	
    	//OWLOntology onto = OWLManager.createOWLOntologyManager().loadOntologyFromOntologyDocument(new File(userDirectory + "/data/projection/testVQS02_top-bottom-propagation.owl"));
    	OWLOntology onto = OWLManager.createOWLOntologyManager().loadOntologyFromOntologyDocument(new File(inputOnto));
    	RunConstraintValidator validator_test = new RunConstraintValidator(onto);
    	
    	validator_test.performDataConstraintValidation();
    	
    }


}
