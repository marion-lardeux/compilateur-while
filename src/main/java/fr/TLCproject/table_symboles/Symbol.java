package fr.TLCproject.table_symboles;
/*classe Symbol
obj : associe différentes informations à un symbole
 */
public class Symbol {
    public enum Kind { VARIABLE, FUNCTION, TYPE, PARAMETER} // je sais pas si le parameter est nécessaire
    private final String name;
    private final Kind kind;
    private final Type type; // si nécessaire enlever les final

    public Symbol(String name, Kind kind,Type type){
        this.name = name;
        this.kind = kind;
        this.type = type;
    
    }
    /* getName()
    obj : getter du nom
    return : retourne le nom du Symbol
     */
    public String getName() { return name; }
    /* getKind()
    obj : getter du Kind (variable, fonction, paramètre,...)
    return : retourne le Kind associé
     */
    public Kind getKind() { return kind; }
    /* getType()
    obj : getter du Type 
    return : retourne le Type associé
     */
    public Type getType() { return type; }
}