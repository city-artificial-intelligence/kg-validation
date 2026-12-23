package uk.ac.city.kg.validation.generic;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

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

    public Map<String, Map<String, Integer>>  makePrettyStats(HashMap<String, String> collectCounts, HashMap<String, String> axiomCounts){

        Map<String, Map<String, Integer>> prettyStats = new LinkedHashMap<>();
        String[] categories = {
                "Class Axioms",
                "Object Property Axioms",
                "Data Property Axioms",
                "Individual Axioms (Assertions)",
                "Annotation Axioms",
                "Declarations & Other"
        };
        for (String cat : categories) {
            prettyStats.put(cat, new TreeMap<>()); // TreeMap keeps keys sorted alphabetically
        }

        // 2. Categorize each axiom from your input map
        int maxNameLength = "Axiom Type".length();
        for (Map.Entry<String, String> entry : axiomCounts.entrySet()) {
            String name = entry.getKey().trim();
            int count = Integer.parseInt(entry.getValue().trim());


            String category = categorizeAxiom(name);
            prettyStats.get(category).put(name, count);
            maxNameLength = Math.max(maxNameLength, name.length() + 2);
        }

        // 3. Configure table formatting
        int nameWidth = Math.max(maxNameLength, 32); // Ensure enough room for category headers
        int countWidth = 8;

        String border = "+" + "-".repeat(nameWidth + 2) + "+" + "-".repeat(countWidth + 2) + "+";
        String rowFormat = "| %-" + nameWidth + "s | %" + countWidth + "d |\n";
        String headerFormat = "| %-" + nameWidth + "s | %" + countWidth + "s |\n";

        // 4. Print the table
        System.out.println(border);
        System.out.printf(headerFormat, "Axiom Type", "Count");
        System.out.println(border);

        int grandTotal = 0;

        for (Map.Entry<String, Map<String, Integer>> group : prettyStats.entrySet()) {
            Map<String, Integer> items = group.getValue();
            if (items.isEmpty()) {
                continue; // Skip empty categories
            }

            // Print subgroup header
            System.out.printf(headerFormat, "[" + group.getKey().toUpperCase() + "]", "");

            int subTotal = 0;
            for (Map.Entry<String, Integer> item : items.entrySet()) {
                System.out.printf(rowFormat, "  " + item.getKey(), item.getValue());
                subTotal += item.getValue();
            }

            // Print subgroup subtotal
            System.out.printf(rowFormat, "  Subtotal", subTotal);
            System.out.println(border);

            grandTotal += subTotal;
        }

        System.out.printf(rowFormat, "GRAND TOTAL", grandTotal);
        System.out.println(border);

        return prettyStats;

    }



    private static String categorizeAxiom(String axiomName) {
        if (axiomName.contains("ObjectProperty")) {
            return "Object Property Axioms";
        } else if (axiomName.contains("DataProperty") || axiomName.equals("DatatypeDefinition")) {
            return "Data Property Axioms";
        } else if (axiomName.contains("Class") || axiomName.equals("DisjointUnion") || axiomName.equals("HasKey")) {
            return "Class Axioms";
        } else if (axiomName.contains("Assertion") && !axiomName.startsWith("Annotation")) {
            return "Individual Axioms (Assertions)";
        } else if (axiomName.contains("Individual")) {
            return "Individual Axioms (Assertions)";
        } else if (axiomName.startsWith("Annotation")) {
            return "Annotation Axioms";
        } else {
            return "Declarations & Other";
        }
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

        stats.makePrettyStats(collectCounts, axiomTypeCounts);

    }
}
