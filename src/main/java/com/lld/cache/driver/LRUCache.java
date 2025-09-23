package com.lld.cache.driver;

import com.lld.cache.policy.EvictionPolicy;
import com.lld.cache.policy.LRUEvictionPolicy;
import org.springframework.cache.Cache;

public class LRUCache<K, V> implements CacheDriver<K, V> {

    int size;
    private EvictionPolicy<K, V> evictionPolicy;

    public LRUCache(int size) {
        this.evictionPolicy = new LRUEvictionPolicy<>();
        this.size = size;
    }

    @Override
    public void add(K key, V value) {
        if(evictionPolicy.getSize() >= size)
            evictionPolicy.evict();
        evictionPolicy.add(key, value);
    }

    @Override
    public V get(K key) {
        return evictionPolicy.get(key);
    }

    @Override
    public void update(K key, V value) {

    }

    public void print() {
        evictionPolicy.display();
    }
}
