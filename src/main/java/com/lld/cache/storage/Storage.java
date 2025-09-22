package com.lld.cache.storage;

public interface Storage<K, V> {

    void add(K key, V value);

    V get(K key);

    void update(K key, V value);

    void remove(K key);
}
