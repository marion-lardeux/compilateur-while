package fr.TLCproject;

import java.io.IOException;

import org.antlr.runtime.ANTLRFileStream;
import org.antlr.runtime.ANTLRStringStream;
import org.antlr.runtime.CharStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.tree.CommonTree;
import org.antlr.runtime.tree.Tree;

import fr.TLCproject.parser.grammar_whileLexer;
import fr.TLCproject.parser.grammar_whileParser;
import fr.TLCproject.table_symboles.ConcreteVisitor;

/**
 * Usage : Main fichier.while [--dot | --types]
 *   (rien)  : affiche l'AST sur une ligne (toStringTree)
 *   --types : affiche l'AST avec le TYPE de chaque noeud (TYPE:texte)
 *   --dot   : affiche l'AST au format Graphviz
 * Code de retour : 0 si le programme est syntaxiquement correct, 1 sinon.
 */
public class Main {
    public static CommonTree parseFile(String path) throws IOException {
        return parseFile(path, true);
    }

    public static CommonTree parseFile(String path, boolean verbose) throws IOException {
        return parse(new ANTLRFileStream(path), verbose);
    }

    public static CommonTree parseString(String source) {
        return parseString(source, true);
    }

    public static CommonTree parseString(String source, boolean verbose) {
        return parse(new ANTLRStringStream(source), verbose);
    }

    private static CommonTree parse(CharStream in, final boolean verbose) {
        grammar_whileLexer lexer = new grammar_whileLexer(in) {
            @Override
            public void emitErrorMessage(String msg) {
                if (verbose) super.emitErrorMessage(msg);
            }
        };
        grammar_whileParser parser = new grammar_whileParser(new CommonTokenStream(lexer)) {
            @Override
            public void emitErrorMessage(String msg) {
                if (verbose) super.emitErrorMessage(msg);
            }
        };
        CommonTree ast;
        try {
            ast = (CommonTree) parser.start().getTree();
        } catch (RecognitionException e) {
            return null;
        }
        int errors = lexer.getNumberOfSyntaxErrors() + parser.getNumberOfSyntaxErrors();
        return errors > 0 ? null : ast;
    }

    public static String withTypes(Tree t) {
        String me = grammar_whileParser.tokenNames[t.getType()] + ":" + t.getText();
        if (t.getChildCount() == 0) return me;
        StringBuilder sb = new StringBuilder("(" + me);
        for (int i = 0; i < t.getChildCount(); i++) {
            sb.append(' ').append(withTypes(t.getChild(i)));
        }
        return sb.append(')').toString();
    }

    public static String toDot(Tree root) {
        StringBuilder sb = new StringBuilder("digraph AST {\n  node [shape=box];\n");
        dot(root, sb, new int[] {0});
        return sb.append("}\n").toString();
    }

    private static int dot(Tree t, StringBuilder sb, int[] compteur) {
        int id = compteur[0]++;
        String type = grammar_whileParser.tokenNames[t.getType()];
        String texte = String.valueOf(t.getText());
        String label = type.equals(texte) ? echapper(texte) : type + "\\n" + echapper(texte);
        sb.append("  n").append(id).append(" [label=\"").append(label).append("\"];\n");
        for (int i = 0; i < t.getChildCount(); i++) {
            int fils = dot(t.getChild(i), sb, compteur);
            sb.append("  n").append(id).append(" -> n").append(fils).append(";\n");
        }
        return id;
    }

    private static String echapper(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage : Main fichier.while [--dot | --types]");
            System.exit(2);
        }
        CommonTree ast = null;
        try {
            ast = parseFile(args[0]);
        } catch (IOException e) {
            System.err.println("Fichier illisible : " + args[0]);
            System.exit(2);
        }
        if (ast == null) {
            System.err.println("REJETE : programme invalide");
            System.exit(1);
        }

        String mode = args.length > 1 ? args[1] : "";
        if (mode.equals("--dot")) {
            System.out.println(toDot(ast));
        } else if (mode.equals("--types")) {
            System.out.println(withTypes(ast));
        } else {
            System.out.println(ast.toStringTree());
        }
        System.out.println("AST annoté : ");
        ConcreteVisitor symbol = new ConcreteVisitor(grammar_whileParser.tokenNames);
        symbol.analyse(ast);
        if (symbol.getNbErreurs() > 0) {
            System.err.println("REJETE : " + symbol.getNbErreurs() + " erreur(s) sémantique(s)");
            System.exit(1);
        }
        if (mode.equals("--annote")) {
            System.out.print(symbol.getAnnotations().afficher(ast));
        }
    }
}