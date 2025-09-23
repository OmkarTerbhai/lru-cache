package com.lld.cache.policy;

import com.lld.cache.lib.DLLNode;

public interface EvictionPolicy<K, V> {

     void evict();

    void markKeyAccessed(K key);

    public void add(K key, V value);

    public V get(K key);

    public int getSize();

    void display();
}
