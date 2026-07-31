package com.haeid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class Test2TtlCacheTest {

    Cache<CacheEntry<String, String>> cache;

    @BeforeEach
    void setUp() {
        cache = new CacheImpl<>(3);
    }

    @Test
    void expiredEntryIsNotReturned() throws InterruptedException {
        cache.put(new TtlAwareCacheEntry<>("a", "1", Duration.ofMillis(100)));

        Thread.sleep(150);

        assertNull(cache.get("a"));
        assertEquals(0, cache.size());
    }

    @Test
    void expiredEntryDoesNotBlockCapacity() throws InterruptedException {
        cache.put(new TtlAwareCacheEntry<>("a", "1", Duration.ofMillis(100)));
        cache.put(new SimpleCacheEntry<>("b", "2"));
        cache.put(new SimpleCacheEntry<>("c", "3"));

        Thread.sleep(150); // expire "a"

        cache.put(new SimpleCacheEntry<>("d", "4"));

        assertNull(cache.get("a"));
        assertEquals(3, cache.size());
    }

    @Test
    void ttlMustBeEvaluatedAgainstCurrentTime() throws Exception {

        cache.put(new TtlAwareCacheEntry<>("a", "1", Duration.ofMillis(500)));
        cache.put(new TtlAwareCacheEntry<>("b", "2", Duration.ofMillis(1_000)));

        assertNotNull(cache.get("a"));

        Thread.sleep(200);

        assertNotNull(cache.get("a"));

        Thread.sleep(400);

        assertNull(cache.get("a"));
        assertNotNull(cache.get("b"));
        assertEquals(1, cache.size());
    }
}