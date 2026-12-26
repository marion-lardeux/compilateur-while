package fr.TLCproject.table_symboles;

import java.util.List;
/*classe Type
obj : gérer le ou les types des symboles (utile pour les vérifications de types durant le parcours)
 */

//gestion des tableaux?
public class Type {
    public enum Base { INT, FLOAT, BOOL, STRING, VOID, ERROR }
    private final Base base;
    private final List<Type> params;   // si fonction
    private final Type returnType; // si fonction
    /* constructeur pour les types de base
    obj : représenter les variables, arguments à type simple
     */
    public Type(Base base) {
        this(base, null, null);
    }
    /* constructeur pour les types plus complexes
    obj : représenter les fonctions ou les structures plus complexes
     */
    public Type(Base base, List<Type> params, Type returnType) {
        this.base = base;
        this.params = params;
        this.returnType = returnType;
    }
    /* getBase()
    obj : getter du type de base
    return : retourne la Base du Symbol
     */
    public Base getBase() { return base; }
    /* getParams()
    obj : getter des paramètres
    return : retourne les paramètres
     */
    public List<Type> getParams() { return params; }
    /* getParams()
    obj : getter du type de retour
    return : retourne le Type de retour
     */
    public Type getReturnType() { return returnType; }
}