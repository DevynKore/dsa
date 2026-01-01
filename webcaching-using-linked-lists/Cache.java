import java.util.LinkedList;

/**
 * An implementation of the CacheInterface using a LinkedList.
 * This implementation enforces a fixed size, MRU (Most Recently Used), and LRU (Least Recently Used) cache policies.
 *
 * @param <K> the type of the key.
 * @param <V> the type of the value, which must implement KeyInterface.
 */
public class Cache<K, V extends KeyInterface<K>> implements CacheInterface<K, V> {

    private final LinkedList<V> cache;
    private final int maxSize;
    private int totalReferences;
    private int cacheHits;

    /**
     * Constructor initializes the cache with a maximum size.
     *
     * @param maxSize the maximum number of entries the cache can hold.
     */
    public Cache(int maxSize) {
        this.cache = new LinkedList<>();
        this.maxSize = maxSize;
        this.totalReferences = 0;
        this.cacheHits = 0;
    }

    @Override
    public V get(K key) {
        totalReferences++;
        for (int i = 0; i < cache.size(); i++) {
            V value = cache.get(i);
            if (value.getKey().equals(key)) {
                cacheHits++;
                // Move the accessed value to the front (MRU)
                cache.remove(i);
                cache.addFirst(value);
                return value;
            }
        }
        // Cache miss
        return null;
    }

    @Override
    public V add(V value) {
        // 1. Check if key is already in cache
        for (int i = 0; i < cache.size(); i++) {
            if (cache.get(i).getKey().equals(value.getKey())) {
                // Replace and return old value
                return cache.set(i, value);
            }
        }
    
        // 2. Key is not in cache => might need to evict if full
        if (cache.size() >= maxSize) {
            cache.removeLast();
        }
    
        // 3. Add new value to the front
        cache.addFirst(value);
    
        // 4. Return null since there was no existing entry for this key
        return null;
    }
    

    @Override
    public V remove(K key) {
        for (int i = 0; i < cache.size(); i++) {
            V value = cache.get(i);
            if (value.getKey().equals(key)) {
                return cache.remove(i); // Remove and return the matched value
            }
        }
        return null; // Key not found
    }

    @Override
    public void clear() {
        cache.clear();
        totalReferences = 0;
        cacheHits = 0;
    }

    @Override
    public String toString() {
        double hitRatio = totalReferences == 0 ? 0 : (cacheHits * 100.0) / totalReferences;
        return String.format(
            "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n" +
            "Cache with %d entries has been created\n" +
            "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n" +
            "Total number of references:        %d\n" +
            "Total number of cache hits:        %d\n" +
            "Cache hit percent:                 %.2f%%\n",
            maxSize, totalReferences, cacheHits, hitRatio
        );
    }
}
