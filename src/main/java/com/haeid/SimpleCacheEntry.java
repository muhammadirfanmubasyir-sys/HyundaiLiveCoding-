package com.haeid;

public class SimpleCacheEntry<K, V> implements CacheEntry<K, V> {

    private final K key;
    private final V value;

    public SimpleCacheEntry(K key, V value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public K getKey() {
        return key;
    }

    @Override
    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "{" + "key=" + getKey() + ", value=" + getValue() + '}';
    }
}
