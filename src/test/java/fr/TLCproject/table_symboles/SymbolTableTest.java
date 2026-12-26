package fr.TLCproject.table_symboles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SymbolTableTest {

    @Test
    void testDoublon() {
        SymbolTable table = new SymbolTable();
        Symbol add = new Symbol("add", Symbol.Kind.FUNCTION, new Type(Type.Base.VOID));
        assertTrue(table.declare(add));
        assertFalse(table.declare(add));
    }

    @Test
    void testBlocEnfant() {
        SymbolTable table = new SymbolTable();
        Symbol add = new Symbol("add", Symbol.Kind.FUNCTION, new Type(Type.Base.VOID));
        table.declare(add);

        table.enterScope();
        assertSame(add, table.resolve("add"));
        table.declare(new Symbol("X", Symbol.Kind.VARIABLE, new Type(Type.Base.INT)));
        assertTrue(table.resolve("X") != null);
        table.exitScope();

        assertNull(table.resolve("X"));
        assertSame(add, table.resolve("add"));
    }
}
