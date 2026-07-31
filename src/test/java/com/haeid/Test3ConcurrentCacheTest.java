package com.haeid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class Test3ConcurrentCacheTest {

    Cache<CacheEntry<String, String>> cache;

    @BeforeEach
    void setUp() {
        cache = new CacheImpl<>(3);
    }

    @Test
    void concurrentAccessIsSafe() throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 1_000_000; i++) {
            final int j = i;
            executor.submit(() -> cache.put(new SimpleCacheEntry<>("k" + j, "v" + j)));
            executor.submit(() -> cache.get("k" + j));
        }

        assertEquals(3, cache.size());

        executor.shutdown();
        assertTrue(executor.awaitTermination(3, TimeUnit.SECONDS));
    }
}
