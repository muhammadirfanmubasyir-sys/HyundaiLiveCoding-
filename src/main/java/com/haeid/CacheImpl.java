package com.haeid;

import java.time.Instant;
import java.util.*;

public class CacheImpl<E extends CacheEntry<?, ?>> implements Cache<E> {

    private Queue<E> mCache = new LinkedList<E>();

    private static  int maxSize = 0;
    private int cacheSize = 0;

    private Map<Object, E> cacheMap = new HashMap<>();

    public CacheImpl(int capacity) {
        maxSize = capacity;
    }

    @Override
    public void put(E entry) {
        checkExpiredItemInQueueAndRemoveIt();

        if (cacheSize + 1 <= maxSize) {
            mCache.offer(entry);

            // new element
            if (cacheMap.get(entry.getKey()) == null) {
                incrementCacheSize();
            }

            cacheMap.put(entry.getKey(), entry);

        }
        else {
            //remove head of queue
            mCache.remove();
            //add new element to head
            mCache.offer(entry);

            // new element
            if (cacheMap.get(entry.getKey()) == null) {
                incrementCacheSize();
            }

            //remove from hashmap
            cacheMap.remove(entry.getKey());
            //add new el to hashmap
            cacheMap.put(entry.getKey(), entry);
        }


    }

    private void incrementCacheSize() {
        cacheSize = cacheSize + 1;

        if (cacheSize > maxSize) cacheSize = maxSize;
    }

    private void decrementCacheSize() {
        cacheSize = cacheSize - 1;

        if (cacheSize < 0) cacheSize = 0;
    }

    @Override
    public E get(Object key) {
        Object obj =  cacheMap.get(key);
        if (obj instanceof TtlAwareCacheEntry) {
            TtlAwareCacheEntry ttlAwareCacheEntry = (TtlAwareCacheEntry) obj;
            if (ttlAwareCacheEntry.getExpireAt().isBefore(Instant.now())) {
                System.out.println("Cache is Expired");
                decrementCacheSize();
                cacheMap.remove(key);
                return null;
            }
        }

        //check if element still exist in queue
        if (! mCache.contains(obj)) return null;

    //    decrementCacheSize();

        return (E) obj;

    }

    //check for expired item in cache and remove it
    public void checkExpiredItemInQueueAndRemoveIt() {
        Iterator<E> iterator = mCache.iterator();
        while (iterator.hasNext()) {
            E item = iterator.next();
            if (item instanceof TtlAwareCacheEntry) {
                TtlAwareCacheEntry oCache = (TtlAwareCacheEntry) item;
                if ( oCache.getExpireAt().isBefore(Instant.now()) ) {
                    System.out.println("Foud expired item");
                    iterator.remove(); //remove from queue
                    cacheMap.remove(oCache.getKey()); //remove from map
                    decrementCacheSize();
                }
            }
        }
    }

    @Override
    public int size() {
        return cacheSize;
    }
}
