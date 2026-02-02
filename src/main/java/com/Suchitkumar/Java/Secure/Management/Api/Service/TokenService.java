/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Service;

/**
 *
 * @author SUCHIT
 */
// security/TokenService.java



import com.Suchitkumar.Java.Secure.Management.Api.Entity.User;
import com.Suchitkumar.Java.Secure.Management.Api.Repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class TokenService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CustomCacheManager<String> tokenCache;
    
    @Value("${app.jwt.secret:your-secret-key}")
    private String jwtSecret;
    
    public String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());
        claims.put("role", user.getRole().getName());
        
        String token = Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 24 hours
                .signWith(SignatureAlgorithm.HS512, jwtSecret.getBytes())
                .compact();
        
        // Cache token with user info
        tokenCache.put("token:" + token, user.getId().toString());
        return token;
    }
    
    public Long validateToken(String token) {
        String userId = tokenCache.get("token:" + token);
        if (userId != null) {
            return Long.parseLong(userId);
        }
        return null;
    }
}

