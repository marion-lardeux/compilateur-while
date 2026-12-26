package fr.TLCproject.table_symboles;
import org.antlr.runtime.tree.CommonTree;
import fr.TLCproject.parser.grammar_whileParser;

public abstract class AbstractSymbolVisitor {
    SymbolTable visitedTable;

    /*analyse(CommonTree noeud)
    obj : Explore un noeud et appelle le traitement associe au type de noeud
    param 1: noeud a etudier
     */
    public void analyse(CommonTree noeud) {
        switch (noeud.getType()) {
            case grammar_whileParser.PROGRAM :
                visitProg();
                break;
            case grammar_whileParser.FUNC :
                visitFunc();
                break;
            case grammar_whileParser.PARAMS :
                visitParams();
                break;
            case grammar_whileParser.BLOCK :
                visitBloc();
                break;
            case grammar_whileParser.AFFECT :
                visitAffect();
                break;
            case grammar_whileParser.VARS :
                visitVars();
                break;
            case grammar_whileParser.EXPRS :
                visitExprs();
                break;
            case grammar_whileParser.FOR_CMD :
                visitFor();
                break;
            case grammar_whileParser.CONS_EXPR :
                visitConsExprs();
                break;
            case grammar_whileParser.RETURNS :
                visitReturns();
                break;
            case grammar_whileParser.NOP_CMD :
                visitNop();
                break;
            case grammar_whileParser.IF_CMD :
                visitIf();
                break;
            case grammar_whileParser.WHILE_CMD :
                visitWhile();
                break;
            case grammar_whileParser.FOREACH_CMD :
                visitForEach();
                break;
            case grammar_whileParser.EQ_EXPR :
                visitEq();
                break;
            case grammar_whileParser.LIST_EXPR :
                visitList();
                break;
            case grammar_whileParser.HD_EXPR :
                visitHd();
                break;
            case grammar_whileParser.TL_EXPR :
                visitTl();
                break;
            case grammar_whileParser.CALL :
                visitCall();
                break;
            case grammar_whileParser.FNAME :
                visitFname();
                break;
            default:
                break;
        }
    }

    public abstract void visitIf();
    public abstract void visitFor();
    public abstract void visitWhile();
    public abstract void visitProg();
    public abstract void visitFunc();
    public abstract void visitParams();
    public abstract void visitBloc();
    public abstract void visitAffect();
    public abstract void visitVars();
    public abstract void visitExprs();
    public abstract void visitConsExprs();
    public abstract void visitReturns();
    public abstract void visitNop();
    public abstract void visitForEach();
    public abstract void visitEq();
    public abstract void visitList();
    public abstract void visitHd();
    public abstract void visitTl();
    public abstract void visitCall();
    public abstract void visitFname();
}
