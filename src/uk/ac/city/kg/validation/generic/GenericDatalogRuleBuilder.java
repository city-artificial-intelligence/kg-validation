package uk.ac.city.kg.validation.generic;

import org.semanticweb.HermiT.model.Atom;
import org.semanticweb.HermiT.model.AtomicConcept;
import org.semanticweb.HermiT.model.DLClause;
import org.semanticweb.HermiT.model.Term;
import org.semanticweb.HermiT.model.Variable;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLSubClassOfAxiom;

public class GenericDatalogRuleBuilder {
    

    public OWLAxiom axiom;
    public DLClause datalogRule;


    public GenericDatalogRuleBuilder(OWLAxiom inputAxiom){
        this.axiom = inputAxiom;
    }


    public DLClause convertSimpleAxiomToDatalogRule(){
        DLClause datalogRule = null;
        if(this.axiom instanceof OWLSubClassOfAxiom){
            OWLSubClassOfAxiom tmp = (OWLSubClassOfAxiom) this.axiom;
            OWLClassExpression body = tmp.getSubClass();
            OWLClassExpression head = tmp.getSuperClass();
            Variable X =Variable.create("X");

            Atom[] headAtoms = new Atom[1];
            Atom newHeadClassAtom = getClassAtom((OWLClass) head, X);
            headAtoms[0] = newHeadClassAtom;

            Atom[] bodyAtoms = new Atom[1];
            Atom newBodyClassAtom = getClassAtom((OWLClass) body, X);
            bodyAtoms[0] = newBodyClassAtom;

            datalogRule = DLClause.create(headAtoms,bodyAtoms);
            System.out.println(datalogRule);
        }else{
        System.out.println("Surprise");
        }
        return datalogRule;
    }



    protected Atom getClassAtom(OWLClass c, Term x) {
		return getClassAtom(c.toStringID(), x);
	}
	
	protected Atom getClassAtom(String cls_iri, Term x) {
		return Atom.create(AtomicConcept.create(cls_iri), x);
	}
}
