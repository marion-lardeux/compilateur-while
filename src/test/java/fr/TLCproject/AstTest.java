package fr.TLCproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.antlr.runtime.tree.CommonTree;
import org.antlr.runtime.tree.Tree;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import fr.TLCproject.parser.grammar_whileParser;

class AstTest {

    private static final Path ROOT = Paths.get("src", "test", "resources", "while");

    static Stream<Path> programmesValides() throws IOException {
        return lister(ROOT.resolve("valid"));
    }

    static Stream<Path> programmesInvalides() throws IOException {
        return lister(ROOT.resolve("non_valid"));
    }

    private static Stream<Path> lister(Path dossier) throws IOException {
        try (Stream<Path> s = Files.list(dossier)) {
            List<Path> fichiers = s.filter(p -> p.toString().endsWith(".while"))
                                   .sorted()
                                   .collect(Collectors.toList());
            return fichiers.stream();
        }
    }

    private static String lire(Path p) throws IOException {
        return new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("programmesValides")
    void testProgrammeValide(Path source) throws IOException {
        Path attendu = Paths.get(source.toString().replaceAll("\\.while$", ".expected"));
        assertTrue(Files.exists(attendu), "fichier .expected manquant pour " + source);

        CommonTree ast = Main.parseFile(source.toString(), false);

        assertNotNull(ast, "programme valide rejete a tort : " + source);
        assertEquals(lire(attendu).trim(), ast.toStringTree());
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("programmesInvalides")
    void testProgrammeInvalide(Path source) throws IOException {
        assertNull(Main.parseFile(source.toString(), false), "programme invalide accepte a tort : " + source);
    }

    @Test
    void testFNAME() {
        CommonTree ast = Main.parseString(
            "function g :\nread X\n%\nY := (foo X bar)\n%\nwrite Y", false);
        assertNotNull(ast);

        CommonTree func = (CommonTree) ast.getChild(0);
        assertEquals(grammar_whileParser.FUNC, func.getType());
        assertEquals(grammar_whileParser.FNAME, func.getChild(0).getType());
        assertEquals("g", func.getChild(0).getText());

        CommonTree call = trouver(ast, grammar_whileParser.CALL);
        assertNotNull(call);
        assertEquals(grammar_whileParser.FNAME, call.getChild(0).getType());
        assertEquals("foo", call.getChild(0).getText());
        assertEquals(grammar_whileParser.SYMBOL, call.getChild(2).getType());
    }

    @Test
    void testTousLesNoeuds() throws IOException {
        int[] attendus = {
            grammar_whileParser.PROGRAM, grammar_whileParser.FUNC, grammar_whileParser.PARAMS,
            grammar_whileParser.RETURNS, grammar_whileParser.BLOCK, grammar_whileParser.AFFECT,
            grammar_whileParser.VARS, grammar_whileParser.EXPRS, grammar_whileParser.NOP_CMD,
            grammar_whileParser.IF_CMD, grammar_whileParser.WHILE_CMD, grammar_whileParser.FOR_CMD,
            grammar_whileParser.FOREACH_CMD, grammar_whileParser.EQ_EXPR, grammar_whileParser.CONS_EXPR,
            grammar_whileParser.LIST_EXPR, grammar_whileParser.HD_EXPR, grammar_whileParser.TL_EXPR,
            grammar_whileParser.CALL, grammar_whileParser.FNAME
        };
        CommonTree ast = Main.parseFile(
            ROOT.resolve("valid").resolve("t_boucles_et_appels.while").toString(), false);
        assertNotNull(ast);

        Set<Integer> presents = new HashSet<>();
        collecterTypes(ast, presents);
        for (int type : attendus) {
            assertTrue(presents.contains(type),
                "type absent de l'AST de reference : " + grammar_whileParser.tokenNames[type]);
        }
        assertTrue(attendus.length == 20 && Arrays.stream(attendus).distinct().count() == 20);
    }

    private static void collecterTypes(Tree t, Set<Integer> out) {
        out.add(t.getType());
        for (int i = 0; i < t.getChildCount(); i++) collecterTypes(t.getChild(i), out);
    }

    private static CommonTree trouver(Tree t, int type) {
        if (t.getType() == type) return (CommonTree) t;
        for (int i = 0; i < t.getChildCount(); i++) {
            CommonTree r = trouver(t.getChild(i), type);
            if (r != null) return r;
        }
        return null;
    }
}