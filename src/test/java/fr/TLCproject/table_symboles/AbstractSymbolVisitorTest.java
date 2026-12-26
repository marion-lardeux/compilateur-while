package fr.TLCproject.table_symboles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.antlr.runtime.tree.CommonTree;
import org.antlr.runtime.tree.Tree;
import org.junit.jupiter.api.Test;

import fr.TLCproject.Main;
import fr.TLCproject.parser.grammar_whileParser;

class AbstractSymbolVisitorTest {

    private static class Espion extends ConcreteVisitor {
        final StringBuilder appels = new StringBuilder();
        @Override public void visitBloc()  { appels.append("visitBloc "); }
        @Override public void visitCall()  { appels.append("visitCall "); }
        @Override public void visitFname() { appels.append("visitFname "); }
    }

    private static CommonTree trouver(Tree t, int type, String texte) {
        for (int i = 0; i < t.getChildCount(); i++) {
            CommonTree c = (CommonTree) t.getChild(i);
            if (c.getType() == type && c.getText().equals(texte)) return c;
            CommonTree r = trouver(c, type, texte);
            if (r != null) return r;
        }
        return null;
    }

    @Test
    void testVariableBLOCK() {
        CommonTree ast = Main.parseString("function f :\nread BLOCK\n%\nY := BLOCK\n%\nwrite Y", false);
        CommonTree variable = trouver(ast, grammar_whileParser.VARIABLE, "BLOCK");
        assertNotNull(variable);

        Espion v = new Espion();
        v.analyse(variable);
        assertEquals("", v.appels.toString().trim());
    }

    @Test
    void testVariableCALL() {
        CommonTree ast = Main.parseString("function f :\nread X\n%\nCALL := X\n%\nwrite CALL", false);
        CommonTree variable = trouver(ast, grammar_whileParser.VARIABLE, "CALL");
        assertNotNull(variable);

        Espion v = new Espion();
        v.analyse(variable);
        assertEquals("", v.appels.toString().trim());
    }

    @Test
    void testFNAME() {
        CommonTree ast = Main.parseString("function f :\nread X\n%\nY := X\n%\nwrite Y", false);
        CommonTree fname = trouver(ast, grammar_whileParser.FNAME, "f");
        assertNotNull(fname);

        Espion v = new Espion();
        v.analyse(fname);
        assertEquals("visitFname", v.appels.toString().trim());
    }
}