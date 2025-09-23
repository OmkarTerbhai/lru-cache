package com.lld.cache.driver;

public interface CacheDriver<K, V> {

    void add(K key, V value);

    V get(K key);

    void update(K key, V value);

    void print();
}
