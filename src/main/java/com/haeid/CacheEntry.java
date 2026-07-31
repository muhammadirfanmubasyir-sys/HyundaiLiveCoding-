package com.haeid;

public interface CacheEntry<K, V> {

    K getKey();

    V getValue();
}
