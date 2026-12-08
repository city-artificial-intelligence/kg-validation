package uk.ac.city.kg.validation.generic;

import java.io.File;
import java.util.Set;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;

/**
 * Main client app, accepting ontology and data as input
 * VisitingClient
 */
public class VisitingClient{




    public static void main(String[] args){

        OWLOntologyManager ontoManager = OWLManager.createOWLOntologyManager();
        GenericAxiomVisitor visitor = new GenericAxiomVisitor();
        //Load the ontology
        String koalaPath = "/home/valentina/Data/protege_ontologies/koala.owl";
        File koalaFile = new File(koalaPath);
        OWLOntology koalaOnto;

       try {
        koalaOnto = ontoManager.loadOntologyFromOntologyDocument(koalaFile);
       } catch (Exception e) {
        koalaOnto = null;
        e.printStackTrace();
       }

        //Visit the ontology and classify axioms

       Set<OWLAxiom> koalaAxioms = koalaOnto.getAxioms();
       for(OWLAxiom axiom: koalaAxioms){
            //System.out.println(axiom.getAxiomType().toString());
            axiom.accept(visitor);
       }

       //print axioms post-classification
       int axiomVisited = visitor.visitedAxioms.size();
       for (int i = 0; i<axiomVisited; i++) {
        System.out.println(visitor.visitedAxioms.get(i));
       }
    }

}
