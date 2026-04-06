package distributedcache;

import java.util.HashMap;
import java.util.Map;

public class Database {
    private final Map<String, String> storage = new HashMap<>();

    public void seed(String key, String value) {
        storage.put(key, value);
    }

    public String fetch(String key) {
        String value = storage.get(key);
        if (value == null) {
            value = "db-value-for-" + key;
            storage.put(key, value);
        }
        return value;
    }
}
