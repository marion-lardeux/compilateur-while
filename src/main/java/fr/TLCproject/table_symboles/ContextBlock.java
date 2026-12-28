package fr.TLCproject.table_symboles;

import java.util.Collection;
import java.util.LinkedHashMap;
/*classe ContextBloc
obj : sauvegarder le contexte d'une portée, un contextbloc doit être supprimé ne peut pas être accédé par ses parents
 */
public class ContextBlock {

    private LinkedHashMap<String, Symbol> table = new LinkedHashMap<>();
    private ContextBlock parent;
    /*ContextBlock(ContextBlock p)
    obj : Constructeur de ContextBlock (autre que le premier Bloc)
    param 1 (ContextBloc) : Bloc parent
     */
    public ContextBlock(ContextBlock p) {
        parent = p;
    }

    /* declare(Symbol p)
    obj : Vérifie l'existence et déclare une variable
    param 1 (Symbol): Déclaration à ajouter
    return : retourne false si le bloc courant contient déjà une déclaration ayant le même nom, true sinon
     */
    public boolean declare(Symbol bloc) {
        if (table.containsKey(bloc.getName())) {
            return false;                     // redéclaration
        }
        table.put(bloc.getName(), bloc); //ajout
        return true;
    }
    /* resolve(String name)
    obj : recherche si l'élément est déjà déclaré en remontant dans les blocs parents 
    param 1 (String): identifiant de l'élément à rechercher
    return : retourne le Symbol associé à l'identifiant ou null s'il n'existe pas
     */
    public Symbol resolve(String name) {
        Symbol s = table.get(name);
        if (s != null) return s;
        if (parent != null) return parent.resolve(name);
        return null;                          //  non déclaré
    }   
    /* getParent()
    obj : getter du parent
    return : retourne le ContextBloc parent
     */
    public ContextBlock getParent() { return parent; }
    /* getSymbols()
    return : les symboles de ce bloc (sans les parents), dans l'ordre de déclaration
     */
    public Collection<Symbol> getSymbols() { return table.values(); }



   
}