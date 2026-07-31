package com.haeid;

public interface Cache<E extends CacheEntry<?, ?>> {

    void put(E entry);

    E get(Object key);

    int size();
}
