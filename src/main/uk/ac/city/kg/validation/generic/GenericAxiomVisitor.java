package uk.ac.city.kg.validation.generic;

import java.util.HashMap;

import org.semanticweb.owlapi.model.OWLAnnotationAssertionAxiom;
import org.semanticweb.owlapi.model.OWLAnnotationPropertyDomainAxiom;
import org.semanticweb.owlapi.model.OWLAnnotationPropertyRangeAxiom;
import org.semanticweb.owlapi.model.OWLAsymmetricObjectPropertyAxiom;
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

import uk.ac.city.kg.validation.generic.AxiomDataCollector.RESOLUTION_TYPE;

/**
 * A generic axiom visitor not tied to any proprietary implementation of Datalog reasoning engine
 * GenericVisitor
 */


public class GenericAxiomVisitor implements OWLAxiomVisitor{
    public int countAxiomsVisited;
    public int axiomIndex;
    public String axiomCode;
    public boolean isDataConstraint;
    public int countDataConstraints;
    public HashMap<Integer, String> visitedAxioms;
    /*Example ax34, [axiomType, fullAxiom, resolved], where resolved means it doesn't
    * need further breakdown.
     */
    public AxiomDataCollector axiomData;
    public HashMap<Integer,AxiomDataCollector> categoriseVisitedAxioms;

    public GenericAxiomVisitor(){
        axiomIndex = 0;
        countAxiomsVisited = 0;
        isDataConstraint = false;
        countDataConstraints = 0;
        visitedAxioms = new HashMap<Integer,String>();
        categoriseVisitedAxioms = new  HashMap<Integer,AxiomDataCollector>();
    }


    @Override
    public void visit(OWLAnnotationAssertionAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        this.axiomData.resolutionUpdate(RESOLUTION_TYPE.NONLOGICAL);
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);
    }

    @Override
    public void visit(OWLSubAnnotationPropertyOfAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        this.axiomData.resolutionUpdate(RESOLUTION_TYPE.NONLOGICAL);
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);

    }

    @Override
    public void visit(OWLAnnotationPropertyDomainAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        this.axiomData.resolutionUpdate(RESOLUTION_TYPE.NONLOGICAL);
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);
    }

    @Override
    public void visit(OWLAnnotationPropertyRangeAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        this.axiomData.resolutionUpdate(RESOLUTION_TYPE.NONLOGICAL);
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);

    }

    @Override
    public void visit(OWLSubClassOfAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.axiomCode = "ax" + String.valueOf(this.axiomIndex);
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        axiomData.axiomIndexUpdate(axiomCode); //at this level is the same
        if(!axiom.getSubClass().isAnonymous() && !axiom.getSuperClass().isAnonymous()){
            axiomData.resolutionUpdate(RESOLUTION_TYPE.RESOLVED);
        }
        if (!axiom.getSubClass().isAnonymous() && axiom.getSuperClass().isAnonymous()){
           // System.out.println("Filler class needs resolution in OWLSubClassOfAxiom" + axiom.toString());
            axiomData.resolutionUpdate(RESOLUTION_TYPE.UNRESOLVED);
            
        }
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);
        
    }

    @Override
    public void visit(OWLNegativeObjectPropertyAssertionAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLAsymmetricObjectPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLReflexiveObjectPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDisjointClassesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDataPropertyDomainAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLObjectPropertyDomainAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLEquivalentObjectPropertiesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLNegativeDataPropertyAssertionAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDifferentIndividualsAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDisjointDataPropertiesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDisjointObjectPropertiesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLObjectPropertyRangeAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLObjectPropertyAssertionAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLFunctionalObjectPropertyAxiom axiom) {
        this.isDataConstraint = false;
        this.axiomIndex++;
        this.countAxiomsVisited++;
        //If it's a named object then it is a simple axiom
        // TODO define an axiom grouping simple -complex -etc...
		if (!axiom.getProperty().isAnonymous()){
			
			this.isDataConstraint=true;
			this.countDataConstraints++;
            //Adding to axiomMap only if it's simple axiom
			//String ax_id = "Ax"+ axiom_index;
			//AxiomMap.put(ax_id, ax);
        }			        

        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLSubObjectPropertyOfAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDisjointUnionAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLSymmetricObjectPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDataPropertyRangeAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLFunctionalDataPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        this.isDataConstraint = false;
        //If it's a named object then it is a simple axiom
        if (!axiom.getProperty().isAnonymous()){
			
			isDataConstraint=true;
			this.countDataConstraints++;
			//String ax_id = "Ax"+ax_index++;
			//AxiomMap.put(ax_id, ax);
        }

        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLEquivalentDataPropertiesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLClassAssertionAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLEquivalentClassesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDataPropertyAssertionAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLTransitiveObjectPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLIrreflexiveObjectPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLSubDataPropertyOfAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLInverseFunctionalObjectPropertyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLSameIndividualAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLSubPropertyChainOfAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLInverseObjectPropertiesAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLHasKeyAxiom axiom) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(SWRLRule rule) {
        this.axiomIndex++;
        this.countAxiomsVisited++;
        //visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
    }

    @Override
    public void visit(OWLDeclarationAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        this.axiomData.resolutionUpdate(RESOLUTION_TYPE.NONLOGICAL);
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);

    }

    @Override
    public void visit(OWLDatatypeDefinitionAxiom axiom) {
        this.axiomData = new AxiomDataCollector(axiom);
        this.axiomIndex++;
        this.countAxiomsVisited++;
        visitedAxioms.put(this.axiomIndex, axiom.getAxiomType().toString());
        categoriseVisitedAxioms.put(this.axiomIndex, axiomData);
    }
    
}
