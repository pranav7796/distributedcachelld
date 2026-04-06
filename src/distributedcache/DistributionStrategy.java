package distributedcache;

public interface DistributionStrategy {
    int selectNode(String key, int nodeCount);
}
