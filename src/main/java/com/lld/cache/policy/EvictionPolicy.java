package com.lld.cache.policy;

public interface EvictionPolicy<K, V> {

     void evict();

    void markKeyAccessed(K key);
}
