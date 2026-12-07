package src;

import java.util.ArrayList;
import java.util.HashMap;

public class ContextBlock {
    private HashMap<String, Object> table = new HashMap<>();
    private ContextBlock parent;
    private ArrayList<ContextBlock> enfants = new ArrayList<>(); 
    Boolean firstElement;

    public ContextBlock(ContextBlock p) {
        parent = p;
        p.addBlock(this);
        firstElement = false;
    }
    public ContextBlock(){
        firstElement = true;
    }
    public void addBlock(ContextBlock fils){
        this.enfants.add(fils);

    }

    public void put(String key, Object value) {
        table.put(key, value);
    }

    public <T> T get(String key, Class<T> type) {
        return type.cast(table.get(key));
    }
    
    public ContextBlock getParent(){
        return parent;
    }
    public ArrayList<ContextBlock> getEnfants(){
        return enfants;
    }

    // Utilisation
    //String nom = block.get("nom", String.class);
    //Integer age = block.get("age", Integer.class);
}