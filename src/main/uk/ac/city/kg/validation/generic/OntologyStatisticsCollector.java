package uk.ac.city.kg.validation.generic;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.AxiomType;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.model.parameters.Imports;

public class OntologyStatisticsCollector {

    public HashMap<String,String> collectSubSetStastitics(OWLOntology inputOnto){

        HashMap<String,String> collectCounts = new HashMap<String,String>();
        /* Metrics (counts)
        * axiom
        *logical axiom
        *declaration axiom
        *class
        *object property 
        *data property
        *individual
        *annotation
        */
        Integer axiom_count = inputOnto.getAxiomCount(Imports.EXCLUDED);
        Integer logical_axiom_count = inputOnto.getLogicalAxiomCount(Imports.EXCLUDED);
        Integer declaration_axiom_count = null;
        collectCounts.put("axiom_count", String.valueOf(axiom_count));
        collectCounts.put("logical_axiom_count", String.valueOf(logical_axiom_count));
        collectCounts.put("declaration_axiom_count", String.valueOf(declaration_axiom_count));

        
        
        Set<OWLClass>base_classes = inputOnto.getClassesInSignature(Imports.EXCLUDED);
        collectCounts.put("class_count", String.valueOf(base_classes.size())); 
		
        
        Set<OWLAxiom> tbox = inputOnto.getTBoxAxioms(Imports.EXCLUDED);
		Set<OWLAxiom> rbox = inputOnto.getRBoxAxioms(Imports.EXCLUDED);
        Set<OWLAxiom> abox = inputOnto.getABoxAxioms(Imports.EXCLUDED);

		collectCounts.put("tbox_size", String.valueOf(tbox.size()));
        collectCounts.put("rbox_size", String.valueOf(rbox.size()));
        collectCounts.put("abox_size", String.valueOf(abox.size()));
    
        
        return collectCounts;

    }

    public HashMap<String, String> collectAxiomTypes(OWLOntology inputOnto){


        HashMap<String, String> axiomCounts = new HashMap<String, String >();

        for (AxiomType<?> type : AxiomType.AXIOM_TYPES) {
            String typeString = type.toString();
            int count = inputOnto.getAxiomCount(type, Imports.EXCLUDED);
            axiomCounts.put(typeString, String.valueOf(count));
        }
        return axiomCounts;
    }

    public static void main(String[] args) {
        OntologyStatisticsCollector stats = new OntologyStatisticsCollector();
        //load sample ontology
        String koalaPath = "/home/valentina/Data/protege_ontologies/koala.owl";
        File koalaFile = new File(koalaPath);
        OWLOntology koalaOnto;
        OWLOntologyManager ontoManager = OWLManager.createOWLOntologyManager();
       try {
        koalaOnto = ontoManager.loadOntologyFromOntologyDocument(koalaFile);
       } catch (Exception e) {
        koalaOnto = null;
        e.printStackTrace();
       }

       HashMap<String,String> collectCounts = stats.collectSubSetStastitics(koalaOnto);

       //TODO pretty print into some table
       for(String metric:collectCounts.keySet()){
        System.out.println(metric + "\t" + collectCounts.get(metric));
       }

        HashMap<String,String> axiomTypeCounts = stats.collectAxiomTypes(koalaOnto);
        for(String type:axiomTypeCounts.keySet()){
            String count = axiomTypeCounts.get(type);
            if (Integer.valueOf(count)>0){
            System.out.println(type + "\t" + count);
        }
                }

    }
}
