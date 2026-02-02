/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author SUCHIT
 */
class CustomCacheManagerTest {
    
    private CustomCacheManager<String> cacheManager;
    
    @BeforeEach
    void setUp() {
        cacheManager = new CustomCacheManager<>();
    }
    
    @Test
    void testCachePutAndGet() {
        cacheManager.put("test-key", "test-value", 10000);
        String value = cacheManager.get("test-key");
        assertEquals("test-value", value);
    }
    
    @Test
    void testCacheExpiry() throws InterruptedException {
        cacheManager.put("expire-key", "expire-value", 100);
        Thread.sleep(150);
        String value = cacheManager.get("expire-key");
        assertNull(value);
    }
}
