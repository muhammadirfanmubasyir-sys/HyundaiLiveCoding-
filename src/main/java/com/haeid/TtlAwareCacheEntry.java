package com.haeid;

import java.time.Duration;
import java.time.Instant;

public class TtlAwareCacheEntry<K, V> extends SimpleCacheEntry<K, V> implements TtlCacheEntry<K, V> {

    private final Instant expireAt;

    public TtlAwareCacheEntry(K key, V value, Duration duration) {
        this(key, value, Instant.now().plus(duration));
    }

    public TtlAwareCacheEntry(K key, V value, Instant expireAt) {
        super(key, value);
        this.expireAt = expireAt;
    }

    @Override
    public Instant getExpireAt() {
        return expireAt;
    }

    @Override
    public String toString() {
        return "{" + "key=" + getKey() + ", value=" + getValue() + ", expireAt=" + getExpireAt() + '}';
    }
}
