package distributedcache;

import java.util.ArrayList;
import java.util.List;

public class DistributedCache {
    private static DistributedCache instance;

    private final List<CacheNode> nodes;
    private final DistributionStrategy distributionStrategy;
    private final Database database;

    private DistributedCache(
            int nodeCount,
            int nodeCapacity,
            String distributionType,
            String evictionType,
            Database database
    ) {
        if (nodeCount <= 0) {
            throw new IllegalArgumentException("nodeCount must be greater than 0");
        }

        this.distributionStrategy = StrategyFactory.createDistribution(distributionType);
        this.database = database;
        this.nodes = new ArrayList<>();

        for (int i = 0; i < nodeCount; i++) {
            EvictionStrategy<String> eviction = StrategyFactory.createEviction(evictionType);
            nodes.add(new CacheNode(nodeCapacity, eviction));
        }
    }

    public static synchronized DistributedCache getInstance(
            int nodeCount,
            int nodeCapacity,
            String distributionType,
            String evictionType,
            Database database
    ) {
        if (instance == null) {
            instance = new DistributedCache(nodeCount, nodeCapacity, distributionType, evictionType, database);
        }
        return instance;
    }

    public String get(String key) {
        CacheNode node = getNode(key);
        String value = node.get(key);

        if (value == null) {
            value = database.fetch(key);
            node.put(key, value);
        }

        return value;
    }

    public void put(String key, String value) {
        CacheNode node = getNode(key);
        node.put(key, value);
    }

    private CacheNode getNode(String key) {
        int index = distributionStrategy.selectNode(key, nodes.size());
        return nodes.get(index);
    }
}
