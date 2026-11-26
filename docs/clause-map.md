# Clause-to-phase map

XML Key Management Specification (XKMS 2.0), W3C Recommendation 28 June 2005. No corrigendum is in force. Pinned copy: `references/REC-xkms2-20050628.html`. Extractor section ids are in `ontology/extracted-manifest.txt`. Every extracted section is a leaf in `ontology/clauses.ttl`, so a requirement on a parent heading is checked. This map is the reference decision. Classes come after it.

## Edition test for XML Signature

Cited edition, bibliographic entry [XML-SIG]: XML-Signature Syntax and Processing, W3C Recommendation, 12 February 2002.

Modeled edition, spine comment of `gufo-xmldsig11` at `657750ebe802879ee703da6aae7b1589ebc253cb`: XML Signature Syntax and Processing Version 1.1, W3C Recommendation 11 April 2013.

The strings do not name the same edition or the same date. The entry is one dated recommendation, not an implementation-defined alternative. T2. The spine does not import `https://hiltonroscoe.com/ns/gufo/xmldsig#`. No signature class is redeclared. No signature class is subclassed.

This owner axiom is false of an XKMS message signing: `xmldsig:appliesCanonicalization rdfs:range c14n:Canonicalization`. The signature ontology states that Canonical XML 1.0 is not in that range. The cited signature requires Canonical XML 1.0. `ontology/citations.ttl` and `markup:alignsWith` in `ontology/alignment.ttl` name that axiom.

## Other incorporated documents

| Document | Cited edition | Row |
|---|---|---|
| gUFO | `http://purl.org/nemo/gufo#` | Import. The spine |
| markup | `https://hiltonroscoe.com/ns/gufo/markup#` | Import. Publication, language, constraint, violation, amends, alignsWith |
| XML Signature | 12 February 2002 | T2. Citation and `markup:alignsWith`. Not an import |
| XML 1.0 | Second Edition, October 2000 | T2. Fifth Edition, 26 November 2008, is the model. Not an import |
| Namespaces in XML | January 1999 | T2. Third Edition, 8 December 2009, is the model. Not an import |
| XML Schema Structures | Second Edition, 28 October 2004 | T2. The 5 April 2012 model is not imported. Declarations are types here |
| XML Schema Datatypes | Second Edition, 28 October 2004 | T2. The 5 April 2012 model is not imported |
| XML Encryption | 10 December 2002 | T4. Citation. No encryption class |
| SOAP 1.2 Part 1 | 24 June 2003 | T4. Citation. No SOAP class |
| Exclusive XML Canonicalization | namespace URI, no dated entry | T4. Citation. The event is not redeclared |
| RFC 2119 | March 1997 | T4. Citation |
| PKCS #1 / RFC 2437 | October 1998 | T4. Citation. The algorithm is not implemented |
| RFC 2459 and X.509 (1997) | January 1999 and June 1997 | T4. Citation |
| RFC 2104, RFC 2246, RFC 2373, RFC 2782, RFC 4013 | the dates in Appendix D | T4. Citation |
| WSDL 2.0 | Working Draft, 3 August 2004 | T4. Draft. Not axiomatized |
| XAdES | W3C Note, 20 February 2003 | T4. Citation |
| P3P 1.0 and CSP | 16 April 2002 and 1985 | T4. Citation |

## Phases

| Phase | Module | Leaves |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Title, version, abstract, status, contents, and the figure list. No domain class |
| P2 | `ontology/protocol.ttl` | Every other extractor section |

A service performs an exchange. The exchange is an event. The message element is not that event. A key binding is a relator between the service and the client. The key-binding element spells the relator and is not the relator. A message signing is an event. It is not the signature element. Validity bounds are qualities of the binding.

`xkms:XkmsElementType` is a `gufo:Type` and `gufo:categorizes` `xkms:XkmsElement`. Each XKMS element class is an instance of that type and a subclass of `xkms:XkmsElement`. There is no local classifies property.

Sections whose normative sentence is a cross-message check, a grammar exclusion, a lexical ban, a byte comparison, entropy, or an operational control are `recorded`. The rationale names that limit. Examples, the schema appendix, and the sample computations are `recorded` for the same reason: a sample is not a production, particle order is a regular language, and HMAC is not an OWL implementation.
