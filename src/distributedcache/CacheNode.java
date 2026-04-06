package distributedcache;

import java.util.HashMap;
import java.util.Map;

public class CacheNode {
    private final int capacity;
    private final Map<String, String> data;
    private final EvictionStrategy<String> evictionStrategy;

    public CacheNode(int capacity, EvictionStrategy<String> evictionStrategy) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be greater than 0");
        }
        this.capacity = capacity;
        this.evictionStrategy = evictionStrategy;
        this.data = new HashMap<>();
    }

    public String get(String key) {
        String value = data.get(key);
        if (value != null) {
            evictionStrategy.onGet(key);
        }
        return value;
    }

    public void put(String key, String value) {
        if (data.containsKey(key)) {
            data.put(key, value);
            evictionStrategy.onPut(key);
            return;
        }

        if (data.size() >= capacity) {
            String toEvict = evictionStrategy.evictCandidate();
            if (toEvict != null) {
                data.remove(toEvict);
                evictionStrategy.onRemove(toEvict);
            }
        }

        data.put(key, value);
        evictionStrategy.onPut(key);
    }
}
