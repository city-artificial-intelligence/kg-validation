

## Logical axiom types

* **SubClassOf** accepts 2 arguments
    * Example: Woman is a type of Human
    * Function: SubClassOf(:Woman, :Human);
    * As Data Constraint: ?
* **EquivalentClasses** accepts n arguments
    * Example: Person and Human are equivalent
    * Function: EquivalentClasses(:Person,:Human)
    * As Data Constraint: We need to decompose this into two SubClassOf axioms SubClassOf(:Person, :Human), SubClassOf(:Human, :Person)
* **DisjointClasses** can accept 2 arguments, or n arguments, but in this case it's a pairwise disjointness
    * Example: Red Wine cannot be White Wine and viceversa
    * Function: DisjointClasses(:RedWine, :WhiteWine)
    * As Data Constraint: ?
* **





## Non-logical axiom types
These axiom types return false for `axiomType.isLogical()`. With respect to our goal of creating data constraints, these axioms are ignored, unless we want to enforce some metadata characteristics.

* **OWLAnnotationAssertionAxiom**
    * Example:
    * Function:

* **OWLAnnotationPropertyDomainAxiom**
    * Example:
    * Function:

* **OWLAnnotationPropertyRangeAxiom**
    * Example:
    * Function:

* **OWLSubAnnotationPropertyOfAxiom**
    * Example:
    * Function:

* **OWLDeclarationAxiom**
    * Example:
    * Function:


From Gemini AI



| # | `AxiomType` Constant | OWL API Interface | Logical? | Functional-Style Syntax Example |
|---|---|---|---|---|
| 1 | `DECLARATION` | `OWLDeclarationAxiom` | No | `Declaration( Class( :Person ) )` |
| 2 | `EQUIVALENT_CLASSES` | `OWLEquivalentClassesAxiom` | Yes | `EquivalentClasses( :Human :Person )` |
| 3 | `SUBCLASS_OF` | `OWLSubClassOfAxiom` | Yes | `SubClassOf( :Student :Person )` |
| 4 | `DISJOINT_CLASSES` | `OWLDisjointClassesAxiom` | Yes | `DisjointClasses( :Cat :Dog )` |
| 5 | `DISJOINT_UNION` | `OWLDisjointUnionAxiom` | Yes | `DisjointUnion( :Wine :RedWine :WhiteWine )` |
| 6 | `CLASS_ASSERTION` | `OWLClassAssertionAxiom` | Yes | `ClassAssertion( :Person :Alice )` |
| 7 | `SAME_INDIVIDUAL` | `OWLSameIndividualAxiom` | Yes | `SameIndividual( :Alice :AliceSmith )` |
| 8 | `DIFFERENT_INDIVIDUALS` | `OWLDifferentIndividualsAxiom` | Yes | `DifferentIndividuals( :Alice :Bob )` |
| 9 | `OBJECT_PROPERTY_ASSERTION` | `OWLObjectPropertyAssertionAxiom` | Yes | `ObjectPropertyAssertion( :hasChild :Alice :Bob )` |
| 10 | `NEGATIVE_OBJECT_PROPERTY_ASSERTION` | `OWLNegativeObjectPropertyAssertionAxiom` | Yes | `NegativeObjectPropertyAssertion( :hasChild :Alice :Charlie )` |
| 11 | `DATA_PROPERTY_ASSERTION` | `OWLDataPropertyAssertionAxiom` | Yes | `DataPropertyAssertion( :hasAge :Alice "30"^^xsd:integer )` |
| 12 | `NEGATIVE_DATA_PROPERTY_ASSERTION` | `OWLNegativeDataPropertyAssertionAxiom` | Yes | `NegativeDataPropertyAssertion( :hasAge :Alice "99"^^xsd:integer )` |
| 13 | `OBJECT_PROPERTY_DOMAIN` | `OWLObjectPropertyDomainAxiom` | Yes | `ObjectPropertyDomain( :hasChild :Parent )` |
| 14 | `OBJECT_PROPERTY_RANGE` | `OWLObjectPropertyRangeAxiom` | Yes | `ObjectPropertyRange( :hasChild :Person )` |
| 15 | `DISJOINT_OBJECT_PROPERTIES` | `OWLDisjointObjectPropertiesAxiom` | Yes | `DisjointObjectProperties( :hasParent :hasChild )` |
| 16 | `SUB_OBJECT_PROPERTY` | `OWLSubObjectPropertyOfAxiom` | Yes | `SubObjectPropertyOf( :hasMother :hasParent )` |
| 17 | `EQUIVALENT_OBJECT_PROPERTIES` | `OWLEquivalentObjectPropertiesAxiom` | Yes | `EquivalentObjectProperties( :hasSpouse :marriedTo )` |
| 18 | `INVERSE_OBJECT_PROPERTIES` | `OWLInverseObjectPropertiesAxiom` | Yes | `InverseObjectProperties( :hasParent :hasChild )` |
| 19 | `SUB_PROPERTY_CHAIN_OF` | `OWLSubPropertyChainOfAxiom` | Yes | `SubObjectPropertyOf( ObjectPropertyChain( :hasParent :hasBrother ) :hasUncle )` |
| 20 | `FUNCTIONAL_OBJECT_PROPERTY` | `OWLFunctionalObjectPropertyAxiom` | Yes | `FunctionalObjectProperty( :hasBiologicalMother )` |
| 21 | `INVERSE_FUNCTIONAL_OBJECT_PROPERTY` | `OWLInverseFunctionalObjectPropertyAxiom` | Yes | `InverseFunctionalObjectProperty( :isBiologicalMotherOf )` |
| 22 | `SYMMETRIC_OBJECT_PROPERTY` | `OWLSymmetricObjectPropertyAxiom` | Yes | `SymmetricObjectProperty( :hasSibling )` |
| 23 | `ASYMMETRIC_OBJECT_PROPERTY` | `OWLAsymmetricObjectPropertyAxiom` | Yes | `AsymmetricObjectProperty( :hasChild )` |
| 24 | `REFLEXIVE_OBJECT_PROPERTY` | `OWLReflexiveObjectPropertyAxiom` | Yes | `ReflexiveObjectProperty( :knows )` |
| 25 | `IRREFLEXIVE_OBJECT_PROPERTY` | `OWLIrreflexiveObjectPropertyAxiom` | Yes | `IrreflexiveObjectProperty( :hasParent )` |
| 26 | `TRANSITIVE_OBJECT_PROPERTY` | `OWLTransitiveObjectPropertyAxiom` | Yes | `TransitiveObjectProperty( :hasAncestor )` |
| 27 | `DATA_PROPERTY_DOMAIN` | `OWLDataPropertyDomainAxiom` | Yes | `DataPropertyDomain( :hasAge :Person )` |
| 28 | `DATA_PROPERTY_RANGE` | `OWLDataPropertyRangeAxiom` | Yes | `DataPropertyRange( :hasAge xsd:nonNegativeInteger )` |
| 29 | `DISJOINT_DATA_PROPERTIES` | `OWLDisjointDataPropertiesAxiom` | Yes | `DisjointDataProperties( :hasBirthDate :hasDeathDate )` |
| 30 | `SUB_DATA_PROPERTY` | `OWLSubDataPropertyOfAxiom` | Yes | `SubDataPropertyOf( :hasNickname :hasName )` |
| 31 | `EQUIVALENT_DATA_PROPERTIES` | `OWLEquivalentDataPropertiesAxiom` | Yes | `EquivalentDataProperties( :hasAge :ageInYears )` |
| 32 | `FUNCTIONAL_DATA_PROPERTY` | `OWLFunctionalDataPropertyAxiom` | Yes | `FunctionalDataProperty( :hasSSN )` |
| 33 | `DATATYPE_DEFINITION` | `OWLDatatypeDefinitionAxiom` | Yes | `DatatypeDefinition( :AdultAge DatatypeRestriction( xsd:integer xsd:minInclusive "18"^^xsd:integer ) )` |
| 34 | `HAS_KEY` | `OWLHasKeyAxiom` | Yes | `HasKey( :Person () ( :hasSSN ) )` |
| 35 | `SWRL_RULE` | `SWRLRule` | Yes | `DLSafeRule( Body( ClassAtom( :Parent Variable( :x ) ) ) Head( ClassAtom( :Person Variable( :x ) ) ) )` |
| 36 | `ANNOTATION_ASSERTION` | `OWLAnnotationAssertionAxiom` | No | `AnnotationAssertion( rdfs:label :Person "Person"@en )` |
| 37 | `SUB_ANNOTATION_PROPERTY_OF` | `OWLSubAnnotationPropertyOfAxiom` | No | `SubAnnotationPropertyOf( :preferredLabel rdfs:label )` |
| 38 | `ANNOTATION_PROPERTY_DOMAIN` | `OWLAnnotationPropertyDomainAxiom` | No | `AnnotationPropertyDomain( :preferredLabel owl:Thing )` |
| 39 | `ANNOTATION_PROPERTY_RANGE` | `OWLAnnotationPropertyRangeAxiom` | No | `AnnotationPropertyRange( :preferredLabel xsd:string )` |
