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



## From OWL Axiom to Datalog rule

Let's start with a simple example. We state that a rain forest is a type of forest.
If we define RainForest and Forest as OWL classes, then the axiom will be
```
SubClassOf(RainForest,Forest)
```
The equivalent form in Datalog will be
```
Forest(X) :- RainForest(X)
```
How do we get there programmatically?


