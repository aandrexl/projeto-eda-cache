package interfaceCache;

public interface EvictionPolicy<K, V> {

    public void put(K key, V value);

    public V get(K key);

    public void eviction();

}
