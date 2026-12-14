package uk.ac.city.kg.validation.generic;


import org.semanticweb.owlapi.model.OWLAxiom;

public class AxiomDataCollector {
    OWLAxiom axiom;
    private String axiomType;
    private RESOLUTION_TYPE resolution;
    private String axiomIndex;
    private String parentAxiomIndex;
    private Integer recursivityDepth;

    public AxiomDataCollector(){
        axiom = null;
        axiomType = null;
        resolution = null;
        axiomIndex = null;
        parentAxiomIndex = null;
        recursivityDepth = 0;
    }

    public AxiomDataCollector(OWLAxiom inputAxiom){
        axiom = inputAxiom;
        axiomType = inputAxiom.getAxiomType().toString();
        resolution = RESOLUTION_TYPE.UNRESOLVED;
  
    }

    public OWLAxiom getAxiom(){
        try{
        return this.axiom;
    }catch(Exception e){
        e.printStackTrace();
        return null;
        }
    }

    public enum RESOLUTION_TYPE {RESOLVED, UNRESOLVED,NONLOGICAL};


    public String getAxiomType(){return this.axiomType;}
    public RESOLUTION_TYPE getResolution(){return this.resolution;}
    public String getAxiomIndex(){return this.axiomIndex;}
    public String getParentAxiomIndex(){return this.parentAxiomIndex;}
    public Integer getRecursivityDepth(){return this.recursivityDepth;}


    public void updateFromAxiom(Integer axiomIndex, OWLAxiom inputAxiom){}

    public void axiomUpdate(OWLAxiom newAxiom){
        this.axiom = newAxiom;
    }
    public void axiomTypeUpdate(String newAxiomType){
        this.axiomType = newAxiomType;
    }

    public void resolutionUpdate(RESOLUTION_TYPE newResolution){
        this.resolution = newResolution;
    }

    public void axiomIndexUpdate(String newAxiomIndex){
        this.axiomIndex = newAxiomIndex;
    }

    public void parentAxiomIndexUpdate(String newParentAxiomIndex){
        this.parentAxiomIndex=newParentAxiomIndex;
    }

    public void recursivityDepthUpdate(Integer newRecursivityDepth){
        this.recursivityDepth=newRecursivityDepth;
    }
}
