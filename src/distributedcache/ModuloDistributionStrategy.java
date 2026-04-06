package distributedcache;

public class ModuloDistributionStrategy implements DistributionStrategy {
    @Override
    public int selectNode(String key, int nodeCount) {
        if (nodeCount <= 0) {
            throw new IllegalArgumentException("nodeCount must be greater than 0");
        }

        int hash = key == null ? 0 : key.hashCode();
        return Math.floorMod(hash, nodeCount);
    }
}
