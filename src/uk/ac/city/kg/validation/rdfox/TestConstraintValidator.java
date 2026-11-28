package uk.ac.city.kg.validation.rdfox;

import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import uk.ac.city.kg.validation.ConstraintValidator;
import uk.ac.city.kg.validation.clause.RuleHelperExtended;
import uk.ac.city.kg.validation.utils.Utility;
import uk.city.kg.validation.constraint.controller.iris.ConstraintCreatorForIRIS;

/**
 * Test class to see the generated datalog clauses for the selected constraints
 */
public class TestConstraintValidator extends ConstraintValidator{

	public TestConstraintValidator(OWLOntology ontology) throws OWLOntologyCreationException {		
		// TODO Auto-generated constructor stub
		super(ontology);
	}

	@Override
	public void performDataConstraintValidation() throws Exception {
				
		String text_constraint_rules = RuleHelperExtended.getTextAndPrefixes(constraint_creator.getDataConstraintsClauses());
		Utility.println(text_constraint_rules);
		
		//constraint_creator.
		
		
	}

	@Override
	protected void setConstraintCreator() {
		//constraint_creator = new ConstraintCreatorForRDFox();
		constraint_creator = new ConstraintCreatorForIRIS();
		
	}

	@Override
	public void printStatistics() {
		// TODO Auto-generated method stub
		
	}

}
