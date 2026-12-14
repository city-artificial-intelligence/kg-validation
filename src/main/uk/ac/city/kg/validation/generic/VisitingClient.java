package uk.ac.city.kg.validation.generic;

import java.io.File;
import java.util.HashMap;
import java.util.Set;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;

import org.semanticweb.owlapi.io.OWLObjectRenderer;
import org.semanticweb.owlapi.manchestersyntax.renderer.ManchesterOWLSyntaxOWLObjectRendererImpl;
import org.semanticweb.owlapi.util.SimpleShortFormProvider;

import uk.ac.city.kg.validation.generic.AxiomDataCollector.RESOLUTION_TYPE;
/**
 * Main client app, accepting ontology and data as input
 * VisitingClient
 */
public class VisitingClient{

public static String axiomRenderer( OWLAxiom axiom){
        // 1. Create the renderer
    OWLObjectRenderer renderer = new ManchesterOWLSyntaxOWLObjectRendererImpl();

    // 2. Attach SimpleShortFormProvider to strip IRIs and prefixes
    renderer.setShortFormProvider(new SimpleShortFormProvider());

    // 3. Render any OWLAxiom to a clean string
    String prettyAxiom = renderer.render(axiom);
    return prettyAxiom;
}




    public static void main(String[] args){
        HashMap<Integer, OWLAxiom> ruleCandidates = new HashMap<Integer, OWLAxiom>();
        HashMap<Integer, OWLAxiom> nonLogicalAxioms = new HashMap<Integer, OWLAxiom>();
        OWLOntologyManager ontoManager = OWLManager.createOWLOntologyManager();
        GenericAxiomVisitor AxiomVisitor = new GenericAxiomVisitor();
        //GenericClassExpressionVisitor expressionVisitor = new GenericClassExpressionVisitor();
        GenericDatalogRuleBuilder buildRule;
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
            //System.out.println(axiomRenderer(axiom));
            axiom.accept(AxiomVisitor);
       }

       //print axioms post-classification
    //    int axiomVisited = AxiomVisitor.visitedAxioms.size();
    //    for (int i = 0; i<axiomVisited; i++) {
    //     System.out.println(AxiomVisitor.visitedAxioms.get(i));
    //    }


    System.out.println("\nThe client visited " + AxiomVisitor.visitedAxioms.size() + " axioms.\n");
    
    int countRuleCandidate = 0;
    int countNonLogical = 0;
    int countUnresolved = 0;

    for (Integer entry: AxiomVisitor.categoriseVisitedAxioms.keySet()){
    AxiomDataCollector fullEntry = AxiomVisitor.categoriseVisitedAxioms.get(entry);
    //System.out.println(fullEntry.getAxiom());
    OWLAxiom axiom1 = fullEntry.getAxiom();
    //String axiomIndex = fullEntry.getAxiomIndex();
    //String axiomType = fullEntry.getAxiomType();
    RESOLUTION_TYPE resolution = fullEntry.getResolution() ;
    if(resolution.equals(RESOLUTION_TYPE.UNRESOLVED)){
        countUnresolved++;
        //System.out.println("Axiom unresolved:\n" + axiomRenderer(axiom1));
        //axiom.accept(expressionVisitor);
    }else if (resolution.equals(RESOLUTION_TYPE.RESOLVED)){
        countRuleCandidate++;
       // System.out.println("Axiom resolved:\n" + axiomRenderer(axiom1));
        ruleCandidates.put(countRuleCandidate, axiom1);
    }else if (resolution.equals(RESOLUTION_TYPE.NONLOGICAL)){
        countNonLogical++;
        nonLogicalAxioms.put(countNonLogical, axiom1);
    }
    }
    System.out.println("There are " + countNonLogical + " non-logical axioms in the ontology");
    System.out.println("There are " + countRuleCandidate + " axiom candidates for Datalog rules");
    System.out.println("There are " + countUnresolved + " unresolved axioms in the ontology");
  for(int i=1; i<=countRuleCandidate; i++){
        OWLAxiom axiom2 = ruleCandidates.get(i);
        System.out.println(axiomRenderer(axiom2));
        buildRule = new GenericDatalogRuleBuilder(axiom2);
        buildRule.convertSimpleAxiomToDatalogRule();
    }

}
}
