package com.haeid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Test1FifoCacheTest {

    Cache<CacheEntry<String, String>> cache;

    @BeforeEach
    void setUp() {
        cache = new CacheImpl<>(3);
    }

    @Test
    void putAndGetWork() {
        cache.put(new SimpleCacheEntry<>("a", "1"));
        cache.put(new SimpleCacheEntry<>("b", "2"));
        cache.put(new SimpleCacheEntry<>("a", "3"));

        assertEquals("3", cache.get("a").getValue());
        assertEquals("2", cache.get("b").getValue());
        assertEquals(2, cache.size());
    }

    @Test
    void evictsFirstInserted() {
        cache.put(new SimpleCacheEntry<>("a", "1"));
        cache.put(new SimpleCacheEntry<>("b", "2"));
        cache.put(new SimpleCacheEntry<>("c", "3"));

        cache.get("a"); // should NOT affect eviction order

        cache.put(new SimpleCacheEntry<>("d", "4"));

        // "a" was inserted first, so it must be evicted
        assertNull(cache.get("a"));

        assertNotNull(cache.get("b"));
        assertNotNull(cache.get("c"));
        assertNotNull(cache.get("d"));

        assertEquals(3, cache.size());
    }

}
