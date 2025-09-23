package com.lld.cache.lib;

public class DoublyLinkedList<K, V> {

    public DLLNode<K, V> head;
    public DLLNode<K, V> tail;

    public DoublyLinkedList() {
        head = new DLLNode<>(null, null);
        tail = new DLLNode<>(null, null);
        head.next = tail;
        tail.prev = head;
    }

    public DLLNode<K, V> addNode(K key, V value) {
        DLLNode<K, V> newN = new DLLNode<>(key, value);
        newN.next = head.next;
        head.next.prev = newN;

        head.next = newN;
        newN.prev = head;

        return newN;
    }

    public void removeNode(DLLNode<K, V> node) {
        DLLNode<K, V> nextN = node.next;
        DLLNode<K, V> prevN = node.prev;

        prevN.next = nextN;
        nextN.prev = prevN;

        node = null;
    }

    public void markNodeAccessed(DLLNode<K, V> node) {
        K nodeKey = node.key;
        V nodeValue = node.value;
        removeNode(node);
        addNode(nodeKey, nodeValue);
    }

    public DLLNode<K, V> removeLast() {
        if(head.next == tail || tail.prev == head) {
            return null;
        }
        DLLNode<K, V> last = tail.prev;
        DLLNode<K, V> ret = new DLLNode<>(last.key, last.value);
        removeNode(tail.prev);
        return ret;
    }
}
