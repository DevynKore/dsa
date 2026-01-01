/**
 * A generic interface for managing a cache of objects, where each object is 
 * associated with a unique key. This interface defines the operations to 
 * retrieve, add, and remove objects from the cache, as well as clearing 
 * the entire cache.
 *
 * @param <K> the type of the key associated with cache entries.
 * @param <V> the type of values stored in the cache. The values must 
 *            implement the {@link KeyInterface} for key association.
 * @author CS321 Instructors, Devyn Korber
 */
public interface CacheInterface<K, V extends KeyInterface<K>> {

    /**
     * Retrieves the value associated with the specified key from the cache.
     *
     * @param key the key whose associated value is to be returned.
     * @return the value associated with the key, or {@code null} if the 
     *         key is not present in the cache.
     */
    public V get(K key);

    /**
     * Adds a value to the cache. If the key of the provided value already exists
     * in the cache, the existing entry will be replaced.
     *
     * @param value the value to be added to the cache.
     * @return the previous value associated with the key, or {@code null} 
     *         if there was no previous value.
     */
    public V add(V value);

    /**
     * Removes the value associated with the specified key from the cache.
     *
     * @param key the key whose associated value is to be removed.
     * @return the removed value, or {@code null} if the key was not present 
     *         in the cache.
     */
    public V remove(K key);

    /**
     * Clears all entries from the cache, leaving it empty.
     */
    public void clear();

    /**
     * Returns a string representation of the cache, including its contents.
     * 
     * {@inheritDoc}
     * @return a string representation of the cache.
     */
    public String toString();
}
