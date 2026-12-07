package src;

public class SymbolVisitor implements InterfaceVisitor{
    ContextBlock currentContext;
    public static void visitIf(nodeIf ifnode){
        System.out.println("if");
    }
    public static void visitFor(nodeFor fornode){
        System.out.println("for");

    }
    public static void visitWhile(nodeWhile whilenode){
        System.out.println("while");
    }
}
