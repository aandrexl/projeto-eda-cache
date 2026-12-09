package fifo;
import interfaceCache.EvictionPolicy;
import java.util.*;

public class FifoCache<K, V> implements EvictionPolicy<K, V>{
    private Fila<K> fila;
    private Map<K, V> objetos;

    public FifoCache(int capacidade) {
        this.fila = new Fila<>(capacidade);
        this.objetos = new HashMap<>();
    }

    @Override
    public void put(Object key, Object value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'put'");
    }

    @Override
    public Object get(Object key) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get'");
    }

    @Override
    public void eviction() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eviction'");
    }

}
