package fr.TLCproject.table_symboles;
import org.antlr.runtime.*;
import org.antlr.runtime.tree.*;

public class ConcreteVisitor extends AbstractSymbolVisitor {

    private int nbErreurs = 0;
    private final Annotations annotations = new Annotations();

    public ConcreteVisitor(String[] tokenNames) {
        super(tokenNames);
    }

    public int getNbErreurs() {
        return nbErreurs;
    }

    public Annotations getAnnotations() {
        return annotations;
    }

    private CommonTree fils(CommonTree n, int i) {
        return (CommonTree) n.getChild(i);
    }

    private String nom(CommonTree n) {
        return n.getText();
    }

    private void erreur(CommonTree n, String message) {
        nbErreurs++;
        System.err.println("Ligne " + n.getLine() + " : " + message);
    }

    private void declarerVariable(CommonTree n) {
        Symbol s = visitedTable.resolve(n.getText());
        if (s == null || s.getKind() == Symbol.Kind.FUNCTION) {
            s = new Symbol(n.getText(), Symbol.Kind.VARIABLE, null);
            visitedTable.declare(s);
        }
        annotations.setSymbole(n, s);
    }

    public void visitProg(CommonTree n) {
        for (int i = 0; i < n.getChildCount(); i++) {
            CommonTree f = fils(n, i);
            if (typeNoeud(f).equals("FUNC")) {
                String nom = nom(fils(f, 0));
                int nbParams = fils(f, 1).getChildCount();
                int nbRetours = fils(f, 3).getChildCount();
                if (!visitedTable.declare(new Symbol(nom, nbParams, nbRetours))) {
                    erreur(f, "fonction redéclarée : " + nom);
                }
            }
        }
        visitChildren(n);
    }

    public void visitFunc(CommonTree n) {
        visitedTable.enterScope();
        annotations.setPortee(n, visitedTable.getCurrentScope());
        visitChildren(n);
        visitedTable.exitScope();
    }

    public void visitFname(CommonTree n) {
        // le nom est déjà déclaré dans visitProg
        annotations.setSymbole(n, visitedTable.resolve(n.getText()));
    }

    public void visitVariable(CommonTree n) {
        declarerVariable(n);
    }

    public void visitParams(CommonTree n) {
        for (int i = 0; i < n.getChildCount(); i++) {
            CommonTree p = fils(n, i);
            if (!visitedTable.declare(new Symbol(p.getText(), Symbol.Kind.PARAMETER, null))) {
                erreur(p, "paramètre en double : " + p.getText());
            }
            annotations.setSymbole(p, visitedTable.resolve(p.getText()));
        }
    }

    public void visitBloc(CommonTree n) {
        visitChildren(n);
    }

    public void visitReturns(CommonTree n) {
        for (int i = 0; i < n.getChildCount(); i++) {
            declarerVariable(fils(n, i));
        }
    }

    public void visitAffect(CommonTree n) {
        CommonTree vars = fils(n, 0);
        CommonTree exprs = fils(n, 1);
        int nbVars = vars.getChildCount();
        int nbExprs = exprs.getChildCount();

        if (nbExprs == 1 && typeNoeud(fils(exprs, 0)).equals("CALL")) {
            CommonTree appel = fils(exprs, 0);
            Symbol f = verifierAppel(appel);
            if (f != null && f.getNbRetours() != nbVars) {
                erreur(appel, "la fonction " + f.getName() + " renvoie " + f.getNbRetours()
                        + " valeur(s), " + nbVars + " variable(s) à affecter");
            }
        } else {
            if (nbExprs != nbVars) {
                erreur(n, "affectation de " + nbExprs + " expression(s) à " + nbVars + " variable(s)");
            }
            analyse(exprs);
        }
        analyse(vars);
    }

    public void visitVars(CommonTree n) {
        for (int i = 0; i < n.getChildCount(); i++) {
            declarerVariable(fils(n, i));
        }
    }

    public void visitNop(CommonTree n) {
    }

    public void visitIf(CommonTree n) {
        visitChildren(n);
    }

    public void visitWhile(CommonTree n) {
        visitChildren(n);
    }

    public void visitFor(CommonTree n) {
        visitChildren(n);
    }

    public void visitForEach(CommonTree n) {
        declarerVariable(fils(n, 0));
        for (int i = 1; i < n.getChildCount(); i++) {
            analyse(fils(n, i));
        }
    }

    public void visitExprs(CommonTree n) {
        visitChildren(n);
    }

    public void visitConsExprs(CommonTree n) {
        visitChildren(n);
    }

    public void visitEq(CommonTree n) {
        visitChildren(n);
    }

    public void visitList(CommonTree n) {
        visitChildren(n);
    }

    public void visitHd(CommonTree n) {
        visitChildren(n);
    }

    public void visitTl(CommonTree n) {
        visitChildren(n);
    }

    public void visitCall(CommonTree n) {
        Symbol f = verifierAppel(n);
        if (f != null && f.getNbRetours() != 1) {
            erreur(n, "la fonction " + f.getName() + " renvoie " + f.getNbRetours()
                    + " valeurs, une seule attendue ici");
        }
    }

    private Symbol verifierAppel(CommonTree n) {
        String nom = nom(fils(n, 0));
        Symbol f = visitedTable.resolve(nom);
        if (f == null || f.getKind() != Symbol.Kind.FUNCTION) {
            erreur(n, "fonction inconnue : " + nom);
            f = null;
        } else if (f.getNbParams() != n.getChildCount() - 1) {
            erreur(n, "la fonction " + nom + " attend " + f.getNbParams()
                    + " paramètre(s), " + (n.getChildCount() - 1) + " fourni(s)");
        }
        for (int i = 1; i < n.getChildCount(); i++) {
            analyse(fils(n, i));
        }
        if (f != null) {
            annotations.setSymbole(n, f);
            annotations.setSymbole(fils(n, 0), f);
        }
        return f;
    }
}
