# How we define data constrains from Ontology axioms

* Clarify ontology, data, KG and what type of data we deal with
* If we have any pre-processing of the data, what is it that we do? Describe normalisation. Anything else?
* What are the theoretical basis to what we do? What compromises are we making when we are outside of OWL2 RL?
* Can the user decide what to use as a constraint in the ontology and what to discard? What is the loss there?
* What is the clean version of the ontology that is ready for our datalog rule generation pipeline?
* What does the pipeline do? Visit, first pass on simple axioms, second pass on complex axioms, stop on max recursivity depth. List of axioms that are not being processed.

## Minimal theoretical background

Ontologies in OWL2, OWL2 RL is a profile for OWL2 which limits the type of axioms we can describe. The good property is that it is possible to translate each OWL2 RL axiom into one Datalog rule. The question is, what do we do with axioms that lie outside of OWL2 RL? 

There are ways to approximate these axioms, this introduces a loss in expressivity.



## Building blocks and pre-requisites

* Fundamentals of OWL API
* Hermit Model for Description Logic clauses
* Object-Oriented visitor pattern

## The visitor pattern for Ontology / Data exploration


The key here is when the axiom "accepts" the visitor, this binds the axiom to the correct visit method in the visitor class.

## From a simple OWL Axiom to Datalog rule

Let's start with a simple example. We state that a rain forest is a type of forest.
If we define RainForest and Forest as OWL classes, then the axiom will be
```
SubClassOf(RainForest,Forest)
```
The equivalent form in Datalog will be `head :- body`
```
Forest(X) :- RainForest(X)
```
How do we get there programmatically?

The axiom visitor class, for example `GenericAxiomVisitor.java`, will contain a visit method that processes as input an OWLSubClassOfAxiom.
The axiom is then decomposed in its subclass, RainForest, and its superclass, Forest.

In general, the program doesn't know ad this stage whether these are atomic or complex classes, so they are treated as `OWLCLassExpression`. 
A different kind of visitor now comes into play, for example `GenericClassExpressionVisitor.java`, which visits the individual components of each class expression.
We presume that the sublclass is already atomic, but the superclass will often need unravelling. See more in next section.

For now, we continue with our example, and both subclass and superclass are "simple". We know this because they are not anonymous.

```
if(!axiom.getSubClass().isAnonymous() && !axiom.getSuperClass().isAnonymous()){
    axiomData.resolutionUpdate("resolved");
```
In OWLAPI if an entity is not anonymous, it means that it has an IRI, therefore we know that we don't need any further unravelling of either class expression.

Using Hermit.model to build the Datalog rule, we are ready to create the individual components (Atoms) of the head and body of the rule.
We create a variable, which is needed in Datalog, then we create two class Atoms, one for the head and one for the body. Finally, we call `DLClause.create` to get the Datalog rule, which is a DLCLause object.

```
Variable X =Variable.create("X");

Atom[] headAtoms = new Atom[1];
Atom newHeadClassAtom = getClassAtom((OWLClass) head, X);
headAtoms[0] = newHeadClassAtom;

Atom[] bodyAtoms = new Atom[1];
Atom newBodyClassAtom = getClassAtom((OWLClass) body, X);
bodyAtoms[0] = newBodyClassAtom;

datalogRule = DLClause.create(headAtoms,bodyAtoms);
```
`OWLSubClassOf` is only one type of axiom the visitor can encounter. We have 30+ axiom types, the full list can be found directly in the OWLAPI Documentation [AxiomType](https://owlcs.github.io/owlapi/apidocs_4/org/semanticweb/owlapi/model/AxiomType.html).

You will see that most all of these types require a visit method, since our visitor classes implement the interface `OWLAxiomVisitor`.

## A visitor for OWL Clas Expressions

Most axioms will be more complex that our simple example. Even though we might not need to convert the most complex ones into data constraints, 





