package com.cache;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LRUCacheTest {
    private LRUCache cache;

    @BeforeEach
    public void setUp() {
        cache = new LRUCache(2); // capacity of 2
    }

    @Test
    public void testPutAndGet() {
        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1)); // returns 1
        assertEquals(2, cache.get(2)); // returns 2
    }

    @Test
    public void testEviction() {
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(3, 3); // evicts key 1
        assertEquals(-1, cache.get(1)); // returns -1 (not found)
        assertEquals(2, cache.get(2)); // returns 2
        assertEquals(3, cache.get(3)); // returns 3
    }

    @Test
    public void testUpdateValue() {
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(1, 10); // update key 1
        assertEquals(10, cache.get(1)); // returns 10
        assertEquals(2, cache.get(2)); // returns 2
    }

    @Test
    public void testOrderOfAccess() {
        cache.put(1, 1);
        cache.put(2, 2);
        cache.get(1); // access key 1
        cache.put(3, 3); // evicts key 2
        assertEquals(-1, cache.get(2)); // returns -1 (not found)
        assertEquals(1, cache.get(1)); // returns 1
        assertEquals(3, cache.get(3)); // returns 3
    }
}