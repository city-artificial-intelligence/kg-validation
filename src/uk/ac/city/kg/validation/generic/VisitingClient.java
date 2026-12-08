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
public class VisitingClient {


    //Load the ontology

    //Visit the ontology
    public static void main(String[] args){

        OWLOntologyManager ontoManager = OWLManager.createOWLOntologyManager();
        GenericVisitor visitor = new GenericVisitor();

        String koalaPath = "/home/valentina/Data/protege_ontologies/koala.owl";
        File koalaFile = new File(koalaPath);
        OWLOntology koalaOnto;

       try {
        koalaOnto = ontoManager.loadOntologyFromOntologyDocument(koalaFile);
       } catch (Exception e) {
        koalaOnto = null;
        e.printStackTrace();
       }
       Set<OWLAxiom> koalaAxioms = koalaOnto.getAxioms();
       for(OWLAxiom axiom: koalaAxioms){
            System.out.println(axiom.getAxiomType().toString());
            axiom.accept(visitor);
       }

    }
    
}
