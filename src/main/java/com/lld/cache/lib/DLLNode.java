package com.lld.cache.lib;

public class DLLNode<K, V> {
    public K key;
    public V value;
    public DLLNode<K, V> next;
    public DLLNode<K, V> prev;

    public DLLNode(K key, V value) {
        this.key = key;
        this.value = value;
        next = null;
        prev = null;
    }
}
