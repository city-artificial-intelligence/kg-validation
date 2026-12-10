package uk.ac.city.kg.validation.generic;

import org.semanticweb.HermiT.model.DLClause;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLSubClassOfAxiom;

public class GenericDatalogRuleBuilder {
    

    public OWLAxiom axiom;
    public DLClause datalogRule;


    public GenericDatalogRuleBuilder(OWLAxiom inputAxiom){
        this.axiom = inputAxiom;
    }


    public void convertSimpleAxiomToDatalogRule(){
        if(this.axiom instanceof OWLSubClassOfAxiom){
            OWLSubClassOfAxiom tmp = (OWLSubClassOfAxiom) this.axiom;
            OWLClassExpression body = tmp.getSubClass();
            OWLClassExpression head = tmp.getSuperClass();
            //DLClause.create(head,body);
            System.out.println(head + " :- " + body);
        }else{
        System.out.println("Surprise");
        }
    }
}
