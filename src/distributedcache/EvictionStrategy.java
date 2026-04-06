package distributedcache;

public interface EvictionStrategy<K> {
    void onPut(K key);
    void onGet(K key);
    K evictCandidate();
    void onRemove(K key);
}
