package distributedcache;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LruEvictionStrategy<K> implements EvictionStrategy<K> {
    private final LinkedHashSet<K> order = new LinkedHashSet<>();

    @Override
    public void onPut(K key) {
        order.remove(key);
        order.add(key);
    }

    @Override
    public void onGet(K key) {
        order.remove(key);
        order.add(key);
    }

    @Override
    public K evictCandidate() {
        Iterator<K> iterator = order.iterator();
        return iterator.hasNext() ? iterator.next() : null;
    }

    @Override
    public void onRemove(K key) {
        order.remove(key);
    }
}
