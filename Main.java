import org.antlr.runtime.*;
import org.antlr.runtime.tree.*;

public class Main {
    /** Parse un fichier et renvoie l'AST, ou null s'il y a des erreurs de syntaxe.*/
    public static CommonTree parse(String path) throws Exception {
        grammar_whileLexer lexer = new grammar_whileLexer(new ANTLRFileStream(path));
        grammar_whileParser parser = new grammar_whileParser(new CommonTokenStream(lexer));
        CommonTree ast = (CommonTree) parser.start().getTree();

        int errors = lexer.getNumberOfSyntaxErrors() + parser.getNumberOfSyntaxErrors();
        if (errors > 0) {
            System.err.println("REJETE : " + errors + " erreur(s) de syntaxe");
            return null;
        }
        return ast;
    }

    public static void main(String[] args) throws Exception {
        CommonTree ast = parse(args[0]);
        if (ast == null) System.exit(1);

        String mode = args.length > 1 ? args[1] : "";
        if (mode.equals("--dot")) {
            System.out.println(new DOTTreeGenerator().toDOT(ast));
        } else {
            System.out.println(ast.toStringTree());
        }
    }
}
