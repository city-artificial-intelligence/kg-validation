package uk.ac.city.kg.validation;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.semanticweb.HermiT.model.Atom;
import org.semanticweb.HermiT.model.DLClause;
import org.semanticweb.HermiT.model.Term;
import org.semanticweb.owlapi.model.OWLAnnotationAssertionAxiom;
import org.semanticweb.owlapi.model.OWLAnnotationPropertyDomainAxiom;
import org.semanticweb.owlapi.model.OWLAnnotationPropertyRangeAxiom;
import org.semanticweb.owlapi.model.OWLAsymmetricObjectPropertyAxiom;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLAxiomVisitor;
import org.semanticweb.owlapi.model.OWLClassAssertionAxiom;
import org.semanticweb.owlapi.model.OWLDataPropertyAssertionAxiom;
import org.semanticweb.owlapi.model.OWLDataPropertyDomainAxiom;
import org.semanticweb.owlapi.model.OWLDataPropertyRangeAxiom;
import org.semanticweb.owlapi.model.OWLDatatypeDefinitionAxiom;
import org.semanticweb.owlapi.model.OWLDeclarationAxiom;
import org.semanticweb.owlapi.model.OWLDifferentIndividualsAxiom;
import org.semanticweb.owlapi.model.OWLDisjointClassesAxiom;
import org.semanticweb.owlapi.model.OWLDisjointDataPropertiesAxiom;
import org.semanticweb.owlapi.model.OWLDisjointObjectPropertiesAxiom;
import org.semanticweb.owlapi.model.OWLDisjointUnionAxiom;
import org.semanticweb.owlapi.model.OWLEquivalentClassesAxiom;
import org.semanticweb.owlapi.model.OWLEquivalentDataPropertiesAxiom;
import org.semanticweb.owlapi.model.OWLEquivalentObjectPropertiesAxiom;
import org.semanticweb.owlapi.model.OWLFunctionalDataPropertyAxiom;
import org.semanticweb.owlapi.model.OWLFunctionalObjectPropertyAxiom;
import org.semanticweb.owlapi.model.OWLHasKeyAxiom;
import org.semanticweb.owlapi.model.OWLInverseFunctionalObjectPropertyAxiom;
import org.semanticweb.owlapi.model.OWLInverseObjectPropertiesAxiom;
import org.semanticweb.owlapi.model.OWLIrreflexiveObjectPropertyAxiom;
import org.semanticweb.owlapi.model.OWLNegativeDataPropertyAssertionAxiom;
import org.semanticweb.owlapi.model.OWLNegativeObjectPropertyAssertionAxiom;
import org.semanticweb.owlapi.model.OWLObjectPropertyAssertionAxiom;
import org.semanticweb.owlapi.model.OWLObjectPropertyDomainAxiom;
import org.semanticweb.owlapi.model.OWLObjectPropertyRangeAxiom;
import org.semanticweb.owlapi.model.OWLReflexiveObjectPropertyAxiom;
import org.semanticweb.owlapi.model.OWLSameIndividualAxiom;
import org.semanticweb.owlapi.model.OWLSubAnnotationPropertyOfAxiom;
import org.semanticweb.owlapi.model.OWLSubClassOfAxiom;
import org.semanticweb.owlapi.model.OWLSubDataPropertyOfAxiom;
import org.semanticweb.owlapi.model.OWLSubObjectPropertyOfAxiom;
import org.semanticweb.owlapi.model.OWLSubPropertyChainOfAxiom;
import org.semanticweb.owlapi.model.OWLSymmetricObjectPropertyAxiom;
import org.semanticweb.owlapi.model.OWLTransitiveObjectPropertyAxiom;
import org.semanticweb.owlapi.model.SWRLRule;

public class ConstraintAxiomVisitor extends ConstraintCreator implements OWLAxiomVisitor{
	protected boolean isDataConstraint;
	protected int numberOfDataConstraint = 0;
	protected Collection<DLClause> data_constraints = new HashSet<DLClause>();
	protected ConstraintClassExpressionVisitor visitor = new ConstraintClassExpressionVisitor();
	protected DataRangeVisitor range_visitor = new DataRangeVisitor();
	private int ax_index;
	private Map<String, OWLAxiom> AxiomMap = new HashMap<String, OWLAxiom>();

	
	@Override
	public void visit(OWLAnnotationAssertionAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLSubAnnotationPropertyOfAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLAnnotationPropertyDomainAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLAnnotationPropertyRangeAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDeclarationAxiom arg0) {
		isDataConstraint=false;
		
	}





	@Override
	public void visit(OWLNegativeObjectPropertyAssertionAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLAsymmetricObjectPropertyAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLReflexiveObjectPropertyAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDisjointClassesAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDataPropertyDomainAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLObjectPropertyDomainAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLEquivalentObjectPropertiesAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLNegativeDataPropertyAssertionAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDifferentIndividualsAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDisjointDataPropertiesAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDisjointObjectPropertiesAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLObjectPropertyRangeAxiom arg0) {
		isDataConstraint=false;
		
	}



	@Override
	public void visit(OWLSubObjectPropertyOfAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDisjointUnionAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLSymmetricObjectPropertyAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDataPropertyRangeAxiom arg0) {
		isDataConstraint=false;
		
	}





	@Override
	public void visit(OWLEquivalentDataPropertiesAxiom arg0) {
		isDataConstraint=false;
		
	}




	@Override
	public void visit(OWLTransitiveObjectPropertyAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLIrreflexiveObjectPropertyAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLSubDataPropertyOfAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLInverseFunctionalObjectPropertyAxiom arg0) {
		isDataConstraint=false;
		
	}





	@Override
	public void visit(OWLSubPropertyChainOfAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLInverseObjectPropertiesAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLHasKeyAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(OWLDatatypeDefinitionAxiom arg0) {
		isDataConstraint=false;
		
	}


	@Override
	public void visit(SWRLRule arg0) {
		isDataConstraint=false;
		
	}
	
	
	@Override
	public void visit(OWLFunctionalObjectPropertyAxiom ax) {
			
	isDataConstraint=false;
	
	
	if (!ax.getProperty().isAnonymous()){
		
		isDataConstraint=true;
		numberOfDataConstraint++;
		String ax_id = "Ax"+ax_index++;
		AxiomMap.put(ax_id, ax);
					
		getClausesForFunctionality(ax.getProperty().asOWLObjectProperty().toStringID(), ax_id);
		
	}
	
}

	
@Override
public void visit(OWLFunctionalDataPropertyAxiom ax) {
	
	isDataConstraint=false;		
	
	if (!ax.getProperty().isAnonymous()){
		
		isDataConstraint=true;
		numberOfDataConstraint++;
		String ax_id = "Ax"+ax_index++;
		AxiomMap.put(ax_id, ax);
		
		getClausesForFunctionality(ax.getProperty().asOWLDataProperty().toStringID(), ax_id);
		
	}			
}


@Override
public void visit(OWLSubClassOfAxiom ax) {
	isDataConstraint=false;		
	
	if (!ax.getSubClass().isAnonymous() && ax.getSuperClass().isAnonymous()){
		String sub_cls = ax.getSubClass().asOWLClass().toStringID();			
		ax.getSuperClass().accept(visitor);			
		
		//System.out.println(ax);
		if (isDataConstraint){
			numberOfDataConstraint++;
			String ax_id = "Ax"+ax_index++;
			AxiomMap.put(ax_id, ax);
			
			switch (visitor.getConstraintType()) {
            	case MIN:
            		getClausesForMinCardinality(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(),
            				visitor.getCardinality(),
            				visitor.isDatatypeProp(),
            				ax_id);
            		break;
            		
            	case MAX:
            		getClausesForMaxCardinality(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(),
            				visitor.getCardinality(),
            				visitor.isDatatypeProp(),
            				ax_id);
            		break;
            		
            	case EXACT: //we add both restrictions
            		getClausesForMinCardinality(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(),
            				visitor.getCardinality(),
            				visitor.isDatatypeProp(),
            				ax_id);
            		getClausesForMaxCardinality(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(),
            				visitor.getCardinality(),
            				visitor.isDatatypeProp(),
            				ax_id);
            		break;
            		
            	case DATAVALUE:
            		getClausesForDataValueRestriction(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getValue(),
            				visitor.getDatatypeIRI(),
            				ax_id);
            		break;
            		
            	case OBJECTVALUE:
            		getClausesForObjectValueRestriction(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(),
            				ax_id);
            		break;
            	
            		
            	case SOME_DATATYPE_FACET:
            		
            		getClausesForSomeDatatypeFacet(
            				sub_cls,
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(), //datatype
            				visitor.getRangeValues(),	            				
            				ax_id);
            		
            		break;
            		
            	case SOME_DATA_NOMINALS:
            		            		
            		getClausesForSomeDataNominals(
            				sub_cls,
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(), //datatype
            				visitor.getRangeValues(),	            			
            				ax_id);	            	
            		
            		break;
            		
            	case SOME_OBJECT_NOMINALS:
            		
        			getClausesForSomeObjectNominals(
        				sub_cls,
        				visitor.getPropertyIRI(),            				
        				visitor.getRangeValues(),
        				ax_id);
        	
        		
        			break;
        			
            	case ONLY_DATA_REST:
            		getClausesForOnlyDatatypeRestriction(
            				sub_cls, 
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(),	//datatype			
            				ax_id);
            		break;
            		
            	case ONLY_DATATYPE_FACET:
            		
            		getClausesForOnlyDatatypeFacet(
            				sub_cls,
            				visitor.getPropertyIRI(),
            				visitor.getFillerIRI(), //datatype
            				visitor.getRangeValues(),	            				
            				ax_id);
            		
            		break;
            		
            	case ONLY_DATA_NOMINALS:
            		
        			getClausesForOnlyDataNominals(
        				sub_cls,
        				visitor.getPropertyIRI(),
        				visitor.getFillerIRI(), //datatype
        				visitor.getRangeValues(),	            			
        				ax_id);	            	
        		
        			break;
        		
            	case ONLY_OBJECT_NOMINALS:
        		
        			getClausesForOnlyObjectNominals(
        				sub_cls,
        				visitor.getPropertyIRI(),            				
        				visitor.getRangeValues(),
        				ax_id);
        	
        		
        			break;
            		
            	
			}			
		}
		
	}				
}


@Override
public void visit(OWLEquivalentClassesAxiom ax) {
	isDataConstraint=false;
	//TODO Split equivalences?
	//TODO Better to split/normalise them outside the checker? Also intersection on the right and union on the left
	//Currently we do not consider them in SOMM
	
}


@Override
public void visit(OWLObjectPropertyAssertionAxiom ax) {
	
	isDataConstraint=false;
	
}


@Override
public void visit(OWLDataPropertyAssertionAxiom ax) {
	isDataConstraint=false;
	
	
}


@Override
public void visit(OWLClassAssertionAxiom ax) {
	isDataConstraint=false;
	
	
}

@Override
public void visit(OWLSameIndividualAxiom ax) {
	isDataConstraint=false;
		
	
}


@Override
protected Atom getNegatedSameAsAtom(Term x, Term y) {
	// TODO Auto-generated method stub
	return null;
}


@Override
protected Atom getDatatypeAtom(String datatype_iri, Term x) {
	// TODO Auto-generated method stub
	return null;
}


@Override
protected Atom getDatatypeRangeConstraintAtom(String datatype_iri, Term x, List<String> constraints,
		boolean reverse_facet) {
	// TODO Auto-generated method stub
	return null;
}


@Override
protected Atom getDatatypeDistinctValueAtom(String datatype_iri, Term x, String value) {
	// TODO Auto-generated method stub
	return null;
}


@Override
protected Atom getNegatedDatatypeAtom(String filler_iri, Term y) {
	// TODO Auto-generated method stub
	return null;
}


@Override
protected void getClausesForOnlyDatatypeRestriction(String cls, String prop_iri, String filler_iri, String ax_id) {
	// TODO Auto-generated method stub
	
}








}


