/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Service;

/**
 *
 * @author SUCHIT
 */
// service/CustomCache.java


import java.util.Map;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// CustomCacheManager.java - Using Java Collections
@Component
public class CustomCacheManager<T> {
    private final Map<String, CacheEntry<T>> cache = new ConcurrentHashMap<>();
        private final AtomicLong hitCount = new AtomicLong(0);
    private final AtomicLong missCount = new AtomicLong(0);
     public void put(String key, T value, long ttlMillis) {
        cache.put(key, new CacheEntry<>(value, ttlMillis));
    }
    
     public T get(String key) {
        CacheEntry<T> entry = cache.get(key);
        if (entry != null && !entry.isExpired()) {
            hitCount.incrementAndGet();
            return entry.value;
        }
        missCount.incrementAndGet();
        cache.remove(key);
        return null;
    }
    
    public void evict(String key) {
        cache.remove(key);
    }
    
    public long getHitCount() { return hitCount.get(); }
    public long getMissCount() { return missCount.get(); }

    void put(String string, String toString) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    private static class CacheEntry<T> {
        final T value;
        final long expiryTime;
        
        CacheEntry(T value, long ttlMillis) {
            this.value = value;
            this.expiryTime = System.currentTimeMillis() + ttlMillis;
        }
        
        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }
}
