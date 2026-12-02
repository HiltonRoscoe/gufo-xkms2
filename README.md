# gUFO-XKMS 2.0

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xkms#`. Turtle prefix `xkms`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


The edition is XML Key Management Specification (XKMS 2.0), W3C Recommendation 28 June 2005. No corrigendum is in force. The pinned copy is `references/REC-xkms2-20050628.html`. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xkms:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/REC-xkms2-20050628.html   W3C Recommendation 28 June 2005
ontology/foundational.ttl            spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl       spine examples, empty
ontology/protocol.ttl                services, exchanges, bindings, elements
ontology/protocol-abox.ttl           one service, one binding, one signing
ontology/alignment.ttl               alignsWith for signature, XML, and namespaces
ontology/citations.ttl               cited edition and modeled edition
ontology/clauses.ttl                 one leaf per extracted section
ontology/coverage.ttl                one Coverage- entry per leaf
ontology/extracted-manifest.txt      re-extraction of the pinned edition
ontology/provisions.tsv              requirement rows from that extraction
cq/                                  competency-question catalogs the gate executes
docs/clause-map.md                   clause to phase map, written before any class
eventb/                              Camille developments and protocol-coverage.ttl
```

## Event-B

Protocol behavior is Camille text under `eventb/`. `eventb/protocol-coverage.ttl` is the registry of those sentences. The spine does not import `eventb/`, and the gate file list does not load it. The coverage vocabulary is `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`, artifact `com.hiltonroscoe.gufo:gufo-eventb-coverage`. This repository does not carry a copy of that vocabulary or of the translator.

Each development is one context, one abstract machine, and one refinement:

```
eventb/service-exchange/     request, pending, status, and collection
eventb/two-phase/            Represent, then the checked nonce
eventb/repeated-request/     the phase-1 identifier and nonce copied forward
eventb/compound-result/      outer success against a missing inner result
eventb/inner-pending/        one inner result pending under outer success
eventb/locate-service/       Locate with or without a security binding
eventb/validate-status/      Valid, Invalid, or Indeterminate
eventb/time-instant/         a query answered or refused
eventb/register-binding/     registration, and proof of possession
eventb/reissue-binding/      a fresh binding for a key already held
eventb/revoke-binding/       revocation of a held key, or by proof of possession
eventb/recover-key/          recovery of a previously escrowed private key
eventb/message-signing/      echoing a request signature, and rejecting it
eventb/opaque-data/          opaque client data returned on the response
eventb/not-bound-auth/       authentication data used only under transport protection
eventb/key-usage/            a usage ignored when the algorithm does not support it
```

Phase constants are machine state. A class is a carrier only when the protocol module's import closure includes it. Sentences with no single after-state, and values whose class that closure does not import, stay `recorded` in the registry.

XML-Signature Syntax and Processing, 12 February 2002, is not the modeled edition of 11 April 2013. The spine does not import `https://hiltonroscoe.com/ns/gufo/xmldsig#`. No signature class is redeclared.

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
