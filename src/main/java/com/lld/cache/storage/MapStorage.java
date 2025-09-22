package com.lld.cache.storage;

import java.util.HashMap;
import java.util.Map;

public class MapStorage<K, V> implements Storage<K, V>{

    Map<K, V> mp;

    public MapStorage() {
        mp = new HashMap<>();
    }

    @Override
    public void add(K key, V value) {
        mp.put(key, value);
    }

    @Override
    public V get(K key) {
        return mp.get(key);
    }

    @Override
    public void update(K key, V value) {
        mp.replace(key, value);
    }

    @Override
    public void remove(K key) {
        mp.remove(key);
    }
}
