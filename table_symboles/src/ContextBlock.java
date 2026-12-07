package src;

import java.util.HashMap;

public class ContextBlock {
    HashMap<String, Object> table = new HashMap<>();
    ContextBlock parentContext;

    public ContextBlock(ContextBlock parent) {
        parentContext = parent;
    }

    public void put(String key, Object value) {
        table.put(key, value);
    }

    public <T> T get(String key, Class<T> type) {
        return type.cast(table.get(key));
    }

    // Utilisation
    //String nom = block.get("nom", String.class);
    //Integer age = block.get("age", Integer.class);
}