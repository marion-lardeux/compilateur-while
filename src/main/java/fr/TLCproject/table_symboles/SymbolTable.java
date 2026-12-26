package fr.TLCproject.table_symboles;
/*classe SymbolTable
obj : Centraliser la gestion des blocs et la création de la table des symboles. -> équivalent à une pile
 */
public class SymbolTable {
    private ContextBlock current;
    /*SymbolTable()
    obj : constructeur
    */
    public SymbolTable() {
        current = new ContextBlock(null);   // portée globale
    }
    /*enterScope()
    obj : équivalent à un push
    */
    public void enterScope() {
        current = new ContextBlock(current);          // push
    }
    /*exitScope()
    obj : équivalent à un pop, nous n'avons plus de référence vers le fils
    */
    public void exitScope() {
        current = current.getParent();         // pop
    }
    /* declare(Symbol p)
    obj : Facilite l'accès au declare du contextBloc courant
    param 1 (Symbol): Déclaration à ajouter
    return : retourne false si le bloc courant contient déjà une déclaration ayant le même nom, true sinon
    */
    public boolean declare(Symbol sym) {
        return current.declare(sym);
    }
    /* resolve(String name)
    obj : Facilite l'accès au resolve du contextBloc courant
    param 1 (String): identifiant de l'élément à rechercher
    return : retourne le Symbol associé à l'identifiant ou null s'il n'existe pas
     */
    public Symbol resolve(String name) {
        return current.resolve(name);
    }
    /* getCurrentScope()
    obj : getter du ContextBloc actuel
    return : retourne le ContextBloc actuel
     */
    public ContextBlock getCurrentScope() { return current; }
    
}
