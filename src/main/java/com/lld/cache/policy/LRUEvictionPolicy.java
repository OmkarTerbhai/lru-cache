package com.lld.cache.policy;

import com.lld.cache.lib.DLLNode;
import com.lld.cache.lib.DoublyLinkedList;
import com.lld.cache.storage.MapStorage;
import com.lld.cache.storage.Storage;

public class LRUEvictionPolicy<K, V> implements EvictionPolicy<K, V> {

    private DoublyLinkedList<K, V> dll;
    private Storage<K, DLLNode<K, V>> storage;

    public LRUEvictionPolicy() {
        dll = new DoublyLinkedList<>();
        storage = new MapStorage<>();
    }

    /**
     * We don't know which key to evict.
     * So find last node from DLL.
     * Take its value, search in map.
     * Remove that entry from Map
     */
    @Override
    public void evict() {
        DLLNode<K, V> lastN = dll.removeLast();
        storage.remove(lastN.key);
    }

    /**
     * To mark key accessed, we have to
     * move that node to head of LL
     * But first we need to find that node from map
     * @param key
     */
    @Override
    public void markKeyAccessed(K key) {
        DLLNode<K, V> foundNode = storage.get(key);
        dll.markNodeAccessed(foundNode);
    }
}
