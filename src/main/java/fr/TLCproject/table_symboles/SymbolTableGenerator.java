package fr.TLCproject.table_symboles;

import org.antlr.runtime.tree.CommonTree;

public class SymbolTableGenerator {
    public static ContextBlock createTable(CommonTree ast, String[] tokenNames) {
        ConcreteVisitor visiteur = new ConcreteVisitor(tokenNames);
        visiteur.analyse(ast);
        return visiteur.visitedTable.getCurrentScope();
    }
}
