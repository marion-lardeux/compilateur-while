package fr.TLCproject.table_symboles;

import org.antlr.runtime.tree.CommonTree;

public abstract class AbstractSymbolVisitor {
    SymbolTable visitedTable = new SymbolTable();
    private final String[] tokenNames;

    /*AbstractSymbolVisitor(String[] tokenNames)
    obj : constructeur
    param 1 : noms des tokens du parser (grammar_whileParser.tokenNames)
     */
    protected AbstractSymbolVisitor(String[] tokenNames) {
        this.tokenNames = tokenNames;
    }

    /*typeNoeud(CommonTree noeud)
    obj : donne le nom du type de token du noeud. A utiliser plutot que getText(),
          car une variable While peut s'appeler CALL, BLOCK, VARS...
     */
    protected String typeNoeud(CommonTree noeud) {
        return tokenNames[noeud.getType()];
    }

    /*analyse(CommonTree noeud)
    obj : Explore un noeud et appelle le traitement associe au type de noeud
    param 1: noeud a etudier
     */
    public void analyse(CommonTree noeud) {
        switch (typeNoeud(noeud)) {
            case "PROGRAM":
                visitProg(noeud);
                break;
            case "FUNC":
                visitFunc(noeud);
                break;
            case "PARAMS":
                visitParams(noeud);
                break;
            case "BLOCK":
                visitBloc(noeud);
                break;
            case "AFFECT":
                visitAffect(noeud);
                break;
            case "VARS":
                visitVars(noeud);
                break;
            case "EXPRS":
                visitExprs(noeud);
                break;
            case "FOR_CMD":
                visitFor(noeud);
                break;
            case "CONS_EXPR":
                visitConsExprs(noeud);
                break;
            case "RETURNS":
                visitReturns(noeud);
                break;
            case "NOP_CMD":
                visitNop(noeud);
                break;
            case "IF_CMD":
                visitIf(noeud);
                break;
            case "WHILE_CMD":
                visitWhile(noeud);
                break;
            case "FOREACH_CMD":
                visitForEach(noeud);
                break;
            case "EQ_EXPR":
                visitEq(noeud);
                break;
            case "LIST_EXPR":
                visitList(noeud);
                break;
            case "HD_EXPR":
                visitHd(noeud);
                break;
            case "TL_EXPR":
                visitTl(noeud);
                break;
            case "CALL":
                visitCall(noeud);
                break;
            case "FNAME":
                visitFname(noeud);
                break;
            case "VARIABLE":
                visitVariable(noeud);
                break;
            default:
                visitChildren(noeud);
                break;
        }
    }

    protected void visitChildren(CommonTree currentNoeud){
        for(int i = 0; i < currentNoeud.getChildCount(); i++){
            analyse((CommonTree) currentNoeud.getChild(i));
        }
    }

    public abstract void visitIf(CommonTree noeud);
    public abstract void visitFor(CommonTree noeud);
    public abstract void visitWhile(CommonTree noeud);
    public abstract void visitProg(CommonTree noeud);
    public abstract void visitFunc(CommonTree noeud);
    public abstract void visitParams(CommonTree noeud);
    public abstract void visitBloc(CommonTree noeud);
    public abstract void visitAffect(CommonTree noeud);
    public abstract void visitVars(CommonTree noeud);
    public abstract void visitExprs(CommonTree noeud);
    public abstract void visitConsExprs(CommonTree noeud);
    public abstract void visitReturns(CommonTree noeud);
    public abstract void visitNop(CommonTree noeud);
    public abstract void visitForEach(CommonTree noeud);
    public abstract void visitEq(CommonTree noeud);
    public abstract void visitList(CommonTree noeud);
    public abstract void visitHd(CommonTree noeud);
    public abstract void visitTl(CommonTree noeud);
    public abstract void visitCall(CommonTree noeud);
    public abstract void visitFname(CommonTree noeud);
    public abstract void visitVariable(CommonTree noeud);
}
