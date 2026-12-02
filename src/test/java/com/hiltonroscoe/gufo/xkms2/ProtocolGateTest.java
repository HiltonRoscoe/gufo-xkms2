package com.hiltonroscoe.gufo.xkms2;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Protocol module. A service performs an exchange. A key binding is a relator.
 * The element that spells it is not the relator. A message signing is an event.
 * XML Signature 1.1 is not imported: the cited edition is 12 February 2002.
 */
class ProtocolGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xkms#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void protocolPassesTheGlobalGate() throws Exception {
        var scanned = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/protocol.ttl"),
                ROOT.resolve("ontology/protocol-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        for (Path file : scanned) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/coverage#>"), file.toString());
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/xmldsig#",
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/xsdstr#",
                    "https://hiltonroscoe.com/ns/gufo/xsddt#",
                    "https://hiltonroscoe.com/ns/gufo/c14n#")) {
                assertFalse(text.contains("owl:imports <" + iri + ">"), file + " " + iri);
                assertFalse(text.contains("rdfs:subClassOf <" + iri), file + " subclass " + iri);
            }
            assertFalse(text.contains("markup:alignsWith a "), file + " redeclares alignsWith");
        }

        var cqs = CqCatalog.read(ROOT.resolve("cq/protocol-cq.ttl"));
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path spine = ROOT.resolve("ontology/foundational.ttl");
        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);

        var files = List.of(
                ROOT.resolve("ontology/protocol.ttl"),
                ROOT.resolve("ontology/protocol-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(NS, spine)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    @Test
    void reasonedModulesDoNotNameTheEventBVocabulary() throws Exception {
        for (Path root : List.of(ROOT.resolve("ontology"), ROOT.resolve("cq"))) {
            try (var paths = Files.walk(root)) {
                for (Path file : paths.filter(path -> path.getFileName().toString().endsWith(".ttl")).toList()) {
                    String text = Files.readString(file, StandardCharsets.UTF_8);
                    assertFalse(text.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"), file.toString());
                }
            }
        }
    }
}
