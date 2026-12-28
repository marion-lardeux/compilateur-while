package fr.TLCproject.table_symboles;

import java.util.IdentityHashMap;
import java.util.Map;
import org.antlr.runtime.tree.Tree;

public class Annotations {
    private final Map<Tree, Symbol> symboles = new IdentityHashMap<>();
    private final Map<Tree, ContextBlock> portees = new IdentityHashMap<>();

    void setSymbole(Tree noeud, Symbol s) { symboles.put(noeud, s); }
    void setPortee(Tree noeud, ContextBlock portee) { portees.put(noeud, portee); }

    public Symbol getSymbole(Tree noeud) { return symboles.get(noeud); }

    public ContextBlock getPortee(Tree noeud) { return portees.get(noeud); }

    public String afficher(Tree racine) {
        StringBuilder sb = new StringBuilder();
        afficher(racine, 0, sb);
        return sb.toString();
    }

    private void afficher(Tree n, int profondeur, StringBuilder sb) {
        for (int i = 0; i < profondeur; i++) sb.append("  ");
        sb.append(n.getText());
        Symbol s = getSymbole(n);
        if (s != null) sb.append("  [").append(decrire(s)).append("]");
        ContextBlock portee = getPortee(n);
        if (portee != null) {
            sb.append("  {");
            String sep = "";
            for (Symbol local : portee.getSymbols()) {
                sb.append(sep).append(local.getName()).append(" : ").append(decrire(local));
                sep = ", ";
            }
            sb.append("}");
        }
        sb.append("\n");
        for (int i = 0; i < n.getChildCount(); i++) {
            afficher(n.getChild(i), profondeur + 1, sb);
        }
    }

    private String decrire(Symbol s) {
        switch (s.getKind()) {
            case FUNCTION:
                return "fonction, " + s.getNbParams() + " param, " + s.getNbRetours() + " retour";
            case PARAMETER:
                return "paramètre";
            default:
                return "variable";
        }
    }
}
