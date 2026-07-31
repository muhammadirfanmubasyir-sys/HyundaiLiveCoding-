package com.haeid;

import java.time.Instant;

public interface TtlCacheEntry<K, V> extends CacheEntry<K, V> {
    
    Instant getExpireAt(); // null = no expiration
}
