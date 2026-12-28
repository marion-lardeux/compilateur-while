package fr.TLCproject.table_symboles;
/*classe Symbol
obj : associe différentes informations à un symbole
 */
public class Symbol {
    public enum Kind { VARIABLE, FUNCTION, TYPE, PARAMETER} // je sais pas si le parameter est nécessaire
    private final String name;
    private final Kind kind;
    private final Type type; // si nécessaire enlever les final
    private final int nbParams;  // si fonction
    private final int nbRetours; // si fonction

    public Symbol(String name, Kind kind,Type type){
        this(name, kind, type, 0, 0);
    }
    /* constructeur pour les fonctions
    obj : mémoriser aussi le nombre de paramètres et de valeurs de retour
     */
    public Symbol(String name, int nbParams, int nbRetours){
        this(name, Kind.FUNCTION, null, nbParams, nbRetours);
    }
    private Symbol(String name, Kind kind, Type type, int nbParams, int nbRetours){
        this.name = name;
        this.kind = kind;
        this.type = type;
        this.nbParams = nbParams;
        this.nbRetours = nbRetours;
    }
    /* getNbParams()
    obj : getter du nombre de paramètres (fonctions uniquement)
     */
    public int getNbParams() { return nbParams; }
    /* getNbRetours()
    obj : getter du nombre de valeurs de retour (fonctions uniquement)
     */
    public int getNbRetours() { return nbRetours; }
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