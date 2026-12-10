package uk.ac.city.kg.validation.generic;

import java.util.ArrayList;
import java.util.List;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLClassExpressionVisitor;
import org.semanticweb.owlapi.model.OWLDataAllValuesFrom;
import org.semanticweb.owlapi.model.OWLDataExactCardinality;
import org.semanticweb.owlapi.model.OWLDataHasValue;
import org.semanticweb.owlapi.model.OWLDataMaxCardinality;
import org.semanticweb.owlapi.model.OWLDataMinCardinality;
import org.semanticweb.owlapi.model.OWLDataSomeValuesFrom;
import org.semanticweb.owlapi.model.OWLIndividual;
import org.semanticweb.owlapi.model.OWLObjectAllValuesFrom;
import org.semanticweb.owlapi.model.OWLObjectComplementOf;
import org.semanticweb.owlapi.model.OWLObjectExactCardinality;
import org.semanticweb.owlapi.model.OWLObjectHasSelf;
import org.semanticweb.owlapi.model.OWLObjectHasValue;
import org.semanticweb.owlapi.model.OWLObjectIntersectionOf;
import org.semanticweb.owlapi.model.OWLObjectMaxCardinality;
import org.semanticweb.owlapi.model.OWLObjectMinCardinality;
import org.semanticweb.owlapi.model.OWLObjectOneOf;
import org.semanticweb.owlapi.model.OWLObjectSomeValuesFrom;
import org.semanticweb.owlapi.model.OWLObjectUnionOf;

import uk.ac.city.kg.validation.ConstraintCreator.CONSTRAINT_TYPE;
import uk.ac.city.kg.validation.DataRangeVisitor;

public class GenericClassExpressionVisitor implements OWLClassExpressionVisitor {
		
    protected DataRangeVisitor range_visitor = new DataRangeVisitor();
    private boolean isDataConstraint;
    private String filler_iri;
    private String prop_iri;		
    private int card;		
    private CONSTRAINT_TYPE type;
    private boolean datatypeProp;
    //List of literals, list of individuals (IRIS) or min/max constraints
    private List<String> range_values = new ArrayList<String>();
            
    private String value;
    private String datatype_iri;


    public GenericClassExpressionVisitor(){
        isDataConstraint = false;
    }
    
    public String getPropertyIRI(){
        return prop_iri;
    }
    
    public String getFillerIRI(){
        return filler_iri;
    }
    
    public int getCardinality(){
        return card;
    }
    
    public CONSTRAINT_TYPE getConstraintType(){
        return type;
    }
    
    public String getValue(){
        return value;
    }
    
    public List<String> getRangeValues(){
        return range_values;
    }
    
    public String getDatatypeIRI(){
        return datatype_iri;
    }
    
    public boolean isDatatypeProp(){
        return datatypeProp;
    }
    

    
    @Override
    public void visit(OWLDataSomeValuesFrom cls_exp) {
        
        isDataConstraint=false;		
        
        if (!cls_exp.getProperty().isAnonymous()){
            
            prop_iri = cls_exp.getProperty().asOWLDataProperty().toStringID();				
            datatypeProp=true;
            card = 1;
            
            if (cls_exp.getFiller().isDatatype()){				
                
                isDataConstraint=true;
                                    
                filler_iri = cls_exp.getFiller().asOWLDatatype().toStringID();					
                type = CONSTRAINT_TYPE.MIN;
                
            }
            else {
                cls_exp.getFiller().accept(range_visitor);
                if (range_visitor.isDatatypeRestrictionRange()){						
                
                    isDataConstraint=true;
                    
                    filler_iri = range_visitor.getDatatypeString();						
                    range_values = range_visitor.getRangeValues();
                    
                    type = CONSTRAINT_TYPE.SOME_DATATYPE_FACET;
                    
                    
                }
                else if (range_visitor.isEnumerationRange()){
                    isDataConstraint=true;
                    
                    filler_iri = range_visitor.getDatatypeString();
                    //System.out.println(filler_iri);
                    range_values = range_visitor.getRangeValues();
                    
                    type = CONSTRAINT_TYPE.SOME_DATA_NOMINALS;
                    
                }
                
                
            }
            
        }
        
        
    }

    @Override
    public void visit(OWLDataAllValuesFrom cls_exp) {
        
        isDataConstraint=false;
        
        //We only take into account the cases restricting the range with list of values or a datatype range
        //Since they are not included in RL and they represent a typical and useful constraint
        
        
        if (!cls_exp.getProperty().isAnonymous()){
        
            prop_iri = cls_exp.getProperty().asOWLDataProperty().toStringID();				
            datatypeProp=true;
            
            
            //Useful to control the validation of data
            if (cls_exp.getFiller().isDatatype()){				
                
                isDataConstraint=true;
                                    
                filler_iri = cls_exp.getFiller().asOWLDatatype().toStringID();					
                type = CONSTRAINT_TYPE.ONLY_DATA_REST;
                
            }
            else{
                cls_exp.getFiller().accept(range_visitor);
                if (range_visitor.isDatatypeRestrictionRange()){						
                
                    isDataConstraint=true;
                    
                    filler_iri = range_visitor.getDatatypeString();						
                    range_values = range_visitor.getRangeValues();
                    
                    type = CONSTRAINT_TYPE.ONLY_DATATYPE_FACET;
                    
                    
                }
                else if (range_visitor.isEnumerationRange()){
                    
                    isDataConstraint=true;
                    
                    filler_iri = range_visitor.getDatatypeString();
                    range_values = range_visitor.getRangeValues();
                    
                    type = CONSTRAINT_TYPE.ONLY_DATA_NOMINALS;
                    
                }
            }
        }				
        
    }

    @Override
    public void visit(OWLDataHasValue cls_exp) {
        
        isDataConstraint=false;
                
        if (!cls_exp.getProperty().isAnonymous()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLDataProperty().toStringID();
            value = cls_exp.getFiller().getLiteral(); //.getValue().getLiteral();
            datatype_iri = cls_exp.getFiller().getDatatype().toStringID();//.getValue().getDatatype().toStringID();
            type = CONSTRAINT_TYPE.DATAVALUE;
            datatypeProp=true;
            
        }
        
                
    }

    @Override
    public void visit(OWLDataMinCardinality cls_exp) {
        
        isDataConstraint=false;
        
        
        if (!cls_exp.getProperty().isAnonymous() && cls_exp.getFiller().isDatatype()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLDataProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLDatatype().toStringID();
            card = cls_exp.getCardinality();
            type = CONSTRAINT_TYPE.MIN;
            datatypeProp=true;
            
        }
        
        
    }

    @Override
    public void visit(OWLDataExactCardinality cls_exp) {
        
        isDataConstraint=false;
                
        if (!cls_exp.getProperty().isAnonymous() && cls_exp.getFiller().isDatatype()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLDataProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLDatatype().toStringID();
            card = cls_exp.getCardinality();
            type = CONSTRAINT_TYPE.EXACT;
            datatypeProp=true;
        }
        
    }

    @Override
    public void visit(OWLDataMaxCardinality cls_exp) {
        
        isDataConstraint=false;
        
        if (!cls_exp.getProperty().isAnonymous() && cls_exp.getFiller().isDatatype()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLDataProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLDatatype().toStringID();
            card = cls_exp.getCardinality();
            type = CONSTRAINT_TYPE.MAX;
            datatypeProp=true;
            
        }
        
        
    }
    
    
    protected boolean containsListOfNominals(OWLClassExpression cls_exp){
        
        range_values.clear();
        
        if (!(cls_exp instanceof OWLObjectOneOf))
            return false;
                                                    
        OWLObjectOneOf nominals = (OWLObjectOneOf)cls_exp;
            
        for (OWLIndividual indiv : nominals.getIndividuals()){
                
            if (indiv.isNamed())
                range_values.add(indiv.asOWLNamedIndividual().toStringID());
                
        }
        
        return range_values.size()>0; 
        
        
    }
    
    
    
    
    @Override
    public void visit(OWLObjectSomeValuesFrom cls_exp) {
        
        isDataConstraint=false;
        
        
        if (!cls_exp.getProperty().isAnonymous()){
            
            prop_iri = cls_exp.getProperty().asOWLObjectProperty().toStringID();
            datatypeProp=false;
            card = 1;
            
            if (!cls_exp.getFiller().isAnonymous()){
        
                isDataConstraint=true;					
                
                filler_iri = cls_exp.getFiller().asOWLClass().toStringID();
                
                type = CONSTRAINT_TYPE.MIN;
                
            }
            else if (containsListOfNominals(cls_exp.getFiller())){										
                
                isDataConstraint=true;
                
                //range_values filled inside the method
                
                //No filler_iri required
                                                        
                type = CONSTRAINT_TYPE.SOME_OBJECT_NOMINALS;
                
            }
        }		
        
        
        
    }

    @Override
    public void visit(OWLObjectAllValuesFrom cls_exp) {
        
        isDataConstraint=false;
        
        //We only take into account the cases restricting the range with list of values or a datatype range
        //Since they are not included in RL and they represent a typical and useful constraint
    
        
        if (!cls_exp.getProperty().isAnonymous()){
            
            prop_iri = cls_exp.getProperty().asOWLObjectProperty().toStringID();
            datatypeProp=false;
                    
            if (containsListOfNominals(cls_exp.getFiller())){										
            
                isDataConstraint=true;
                
                //range_values filled inside the method
                
                //No filler_iri required
                                                        
                type = CONSTRAINT_TYPE.ONLY_OBJECT_NOMINALS;
            }	
        }
        
        
        
                
    }

    @Override
    public void visit(OWLObjectHasValue cls_exp) {
        
        isDataConstraint=false;
                
        if (!cls_exp.getProperty().isAnonymous() && cls_exp.getFiller().isNamed()){ //also accessed as getFiller?
                    
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLObjectProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLNamedIndividual().toStringID();
            type = CONSTRAINT_TYPE.OBJECTVALUE;
            datatypeProp=false;
            
        }
        
        
        
    }

    @Override
    public void visit(OWLObjectMinCardinality cls_exp) {
        
        isDataConstraint=false;
        
        
        if (!cls_exp.getProperty().isAnonymous() && !cls_exp.getFiller().isAnonymous()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLObjectProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLClass().toStringID();
            card = cls_exp.getCardinality();
            type = CONSTRAINT_TYPE.MIN;
            datatypeProp=false;
            
        }
        
    }

    @Override
    public void visit(OWLObjectExactCardinality cls_exp) {
        
        isDataConstraint=false;
        
        if (!cls_exp.getProperty().isAnonymous() && !cls_exp.getFiller().isAnonymous()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLObjectProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLClass().toStringID();
            card = cls_exp.getCardinality();
            type = CONSTRAINT_TYPE.EXACT;
            datatypeProp=false;
            
        }
        
    }

    @Override
    public void visit(OWLObjectMaxCardinality cls_exp) {
        
        isDataConstraint=false;
        
        if (!cls_exp.getProperty().isAnonymous() && !cls_exp.getFiller().isAnonymous()){
            
            isDataConstraint=true;
            
            prop_iri = cls_exp.getProperty().asOWLObjectProperty().toStringID();
            filler_iri = cls_exp.getFiller().asOWLClass().toStringID();
            card = cls_exp.getCardinality();
            type = CONSTRAINT_TYPE.MAX;
            datatypeProp=false;
            
        }
        
    }

    
    
    
    
    @Override
    public void visit(OWLObjectHasSelf cls_exp) {		
        
        isDataConstraint=false;
        
        
    }
    
    
    
    
    @Override
    public void visit(OWLClass cls_exp) {	
        isDataConstraint=false;
    }

    @Override
    public void visit(OWLObjectIntersectionOf cls_exp) {
        isDataConstraint=false;
        
    }

    @Override
    public void visit(OWLObjectUnionOf cls_exp) {
        isDataConstraint=false;
        
    }

    @Override
    public void visit(OWLObjectComplementOf cls_exp) {
        isDataConstraint=false;
        
    }



    @Override
    public void visit(OWLObjectOneOf cls_exp) {
        isDataConstraint=false;
        
    }
}
//end visitor class expression: cardinalities/range visitor

