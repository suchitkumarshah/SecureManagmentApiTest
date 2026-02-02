/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Security;

/**
 *
 * @author SUCHIT
 */
// src/main/java/com/example/usermanagement/security/JwtTokenService.java



import com.Suchitkumar.Java.Secure.Management.Api.Entity.User;
import com.Suchitkumar.Java.Secure.Management.Api.Entity.UserClaims;
import com.Suchitkumar.Java.Secure.Management.Api.Service.CustomCacheManager;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
@Service
public class JwtTokenService {
    
    private final SecretKey secretKey;
    private final CustomCacheManager<String> tokenCache;
    
    public JwtTokenService(@Value("${app.jwt.secret}") String jwtSecret,
                          CustomCacheManager<String> tokenCache) {
        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        this.tokenCache = tokenCache;
    }
    
    public String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());
        claims.put("roleId", user.getRole().getId());
        claims.put("roleName", user.getRole().getName());
        
        String jwtToken = Jwts.builder().setSubject(user.getUsername()).setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
            .signWith(SignatureAlgorithm.HS256, secretKey).compact();
        
        // Cache token -> userId mapping
        tokenCache.put("token:" + jwtToken, user.getId().toString(), 24 * 60 * 60 * 1000L);
        return jwtToken;
    }
    
    public UserClaims validateToken(String token) {
        String userIdStr = tokenCache.get("token:" + token);
        if (userIdStr == null) return null;
        
        // Additional JWT validation
        try {
            Claims claims;
          claims = (Claims) Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);

            
            return new UserClaims(
                Long.parseLong(userIdStr),
                claims.get("username", String.class),
                Long.parseLong(claims.get("roleId", String.class)),
                claims.get("roleName", String.class)
            );
        } catch (JwtException e) 
        {
            String t = token;
           tokenCache.toString();
           System.out.println("Exception "+tokenCache);
            return null;
        }
    }
    
   
}

