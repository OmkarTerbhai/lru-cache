package com.lld.cache.policy;

import com.lld.cache.lib.DLLNode;
import com.lld.cache.lib.DoublyLinkedList;
import com.lld.cache.storage.MapStorage;
import com.lld.cache.storage.Storage;

public class LRUEvictionPolicy<K, V> implements EvictionPolicy<K, V> {

    private DoublyLinkedList<K, V> dll;
    private Storage<K, DLLNode<K, V>> storage;
    int size;

    public LRUEvictionPolicy() {
        dll = new DoublyLinkedList<>();
        storage = new MapStorage<>();
        this.size = 0;
    }

    /**
     * We don't know which key to evict.
     * So find last node from DLL.
     * Take its value, search in map.
     * Remove that entry from Map
     */
    @Override
    public void evict() {
        System.out.println("Evicting from cache...");
        DLLNode<K, V> lastN = dll.removeLast();
        storage.remove(lastN.key);
        System.out.println("Evicted " + lastN.key);
        size--;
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


    public void add(K key, V value) {
       DLLNode<K, V> newNode = dll.addNode(key, value);
       storage.add(key, newNode);
       size++;
    }

    public V get(K key) {
        DLLNode<K, V> node = storage.get(key);
        markKeyAccessed(key);
        return node.value;
    }

    @Override
    public int getSize() {
        return this.size;
    }

    public void display() {
        DLLNode<K, V> t = dll.head;

        while(t != null) {
            System.out.print(t.key + " | " + t.value + "-> ");
            t = t.next;
        }

    }
}
