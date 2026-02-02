/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.SeCURITY;

import com.Suchitkumar.Java.Secure.Management.Api.Service.CustomCacheManager;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import com.Suchitkumar.Java.Secure.Management.Api.Security.JwtTokenService;

/**
 *
 * @author SUCHIT
 */
// TestSecurityConfig.java
@TestConfiguration
public class TestSecurityConfig {
    
    @Bean
    @Primary
    public JwtTokenService jwtTokenService()
    {
        return new JwtTokenService("test-secret", new CustomCacheManager<>());
    }
}
