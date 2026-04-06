package distributedcache;

public final class StrategyFactory {
    private StrategyFactory() {
    }

    public static DistributionStrategy createDistribution(String type) {
        if ("MODULO".equalsIgnoreCase(type)) {
            return new ModuloDistributionStrategy();
        }
        throw new IllegalArgumentException("Unsupported distribution strategy: " + type);
    }

    public static EvictionStrategy<String> createEviction(String type) {
        if ("LRU".equalsIgnoreCase(type)) {
            return new LruEvictionStrategy<>();
        }
        throw new IllegalArgumentException("Unsupported eviction strategy: " + type);
    }
}
