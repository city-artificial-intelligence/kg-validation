/*
 * A class to test whether the data conforms to the ontology. For example, if the ontology expects Margherita pizza
 * to have at most 3 ingredients, then data presenting it as with 5 ingredients should throw an error.
 *
 */



package uk.ac.city.kg.validation;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.AxiomType;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLEntity;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.model.OWLSubClassOfAxiom;
import org.semanticweb.owlapi.model.parameters.Imports;

public class TestDataConformity {
	
	public static String convertExistentialToDatalog(OWLAxiom axiom) {
		
		String rule = null;
		String axiomType = axiom.getAxiomType().toString();
		//System.out.println(axiomType);
		if (axiomType.equals("SubClassOf")){
			//SubClassOf(A ObjectSomeValuesFrom(R,B))
			Set<OWLClass> LHS = ((OWLSubClassOfAxiom)axiom).getSubClass().getClassesInSignature(); // this gives me the LHS of the subsumption
			Set<OWLObjectProperty> RHS_p = ((OWLSubClassOfAxiom)axiom).getSuperClass().getObjectPropertiesInSignature();
			Set<OWLClass> RHS_c = ((OWLSubClassOfAxiom)axiom).getSuperClass().getClassesInSignature();
			
			System.out.println("\n\nFull axiom:\n" + axiom);
			System.out.println("\nLeft Hand Side of subsumption");
			System.out.println(LHS);
			System.out.println("Properties" + RHS_p);
			System.out.println("Filler class" + RHS_c);
			
			if (LHS.size()==1 && RHS_p.size() ==1 && RHS_c.size() ==1){
				
			}
		}
		
		return rule;
	}
	
	public static void main(String[] args) {
		
		OWLOntologyManager ontoManager = OWLManager.createOWLOntologyManager();
		
		// load input data
		
		
		//load ontology
		
		String koalaPath = "/home/valentina/Data/protege_ontologies/koala.owl";
		File koalaFile = new File(koalaPath);
		OWLOntology koalaOnto = null;
		try {
			koalaOnto = ontoManager.loadOntologyFromOntologyDocument(koalaFile);
			assertNotNull(koalaOnto);
		}catch(Exception e) {
			System.out.println("I am in catch");
			e.printStackTrace();
		}

		Set<OWLEntity> ontoSignature = koalaOnto.getSignature();
//		for (OWLEntity ent: ontoSignature) {
//			System.out.println(ent + "\t" + ent.getEntityType());
//		}
		
		// for (OWLClass cls : koalaOnto.getClassesInSignature()) {
	    //        assertNotNull(cls);
	    //        System.out.println(cls);
		//perform validation
		// }
		
		/*
		 * Separate TBox from ABox
		 */
		
		Set<OWLAxiom> allAxioms = koalaOnto.getAxioms(Imports.EXCLUDED);
		Set<OWLAxiom> rboxAxioms = koalaOnto.getRBoxAxioms(Imports.EXCLUDED);
		Set<OWLAxiom> tboxAxioms = koalaOnto.getTBoxAxioms(Imports.EXCLUDED);
		Set<OWLAxiom> dataAxioms = koalaOnto.getABoxAxioms(Imports.EXCLUDED);
		System.out.println("There are " + dataAxioms.size() + " ABox axioms over a total of " + allAxioms.size() + " axioms");
		System.out.println("There are " + tboxAxioms.size() + " TBox axioms over a total of " + allAxioms.size() + " axioms");
		System.out.println("There are " + rboxAxioms.size() + " RBox axioms over a total of " + allAxioms.size() + " axioms");
		
//		System.out.println("\nAbox\n");
//		for(OWLAxiom ax : dataAxioms) {
//			System.out.println(ax);
//		}
		
		System.out.println("\nTbox\n");
		for(OWLAxiom ax : tboxAxioms) {
			System.out.println(ax);
		}
		
		Set<OWLAxiom> otherAxioms = new HashSet<OWLAxiom>(allAxioms);
		otherAxioms.removeAll(dataAxioms);
		otherAxioms.removeAll(tboxAxioms);
		System.out.println("Non-logical axioms are " + otherAxioms.size());
		assertEquals(allAxioms.size(), dataAxioms.size() + tboxAxioms.size() + rboxAxioms.size() + otherAxioms.size());
		int declarationCount = koalaOnto.getAxiomCount(AxiomType.DECLARATION, Imports.EXCLUDED);
		int annotationCount = koalaOnto.getAxiomCount(AxiomType.ANNOTATION_ASSERTION, Imports.EXCLUDED);
		System.out.println("Of which, declarations: " + declarationCount + "\t annotation assertions:" + annotationCount);
//		for(OWLAxiom ax:otherAxioms) {
//			System.out.println(ax.getAxiomType() + "\t" + ax);
//		}
		
		HashMap<String, String> datalog_existential = new HashMap<String, String>();
		//ObjectSomeValuesFrom existential restrictions in tbox
		// What about DataSomeValuesFrom?
		System.out.println("\n\nFinding existential restrictions via ObjectsSomeValuesFrom");
		for(OWLAxiom ax:tboxAxioms) {
			if (ax.toString().contains("ObjectSomeValuesFrom")) {
				//System.out.println(ax);
			String datalog_conversion = convertExistentialToDatalog(ax);
			datalog_existential.put(ax.toString(), datalog_conversion);}
		}
		
//		System.out.println("\n\nFinding cardinality restrictions");
//		for(OWLAxiom ax:tboxAxioms) {
//			if (ax.toString().contains("Cardinality")) System.out.println(ax);
//		}

	}	
}
