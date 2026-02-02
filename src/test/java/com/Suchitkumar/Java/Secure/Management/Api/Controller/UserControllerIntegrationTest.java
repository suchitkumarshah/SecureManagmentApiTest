/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Controller;

import com.Suchitkumar.Java.Secure.Management.Api.DTO.LoginRequest;
import com.Suchitkumar.Java.Secure.Management.Api.DTO.LoginResponse;
import com.Suchitkumar.Java.Secure.Management.Api.DTO.RegisterRequest;
import com.Suchitkumar.Java.Secure.Management.Api.DTO.UserResponse;
import com.Suchitkumar.Java.Secure.Management.Api.Repository.UserRepository;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.containers.PostgreSQLContainer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.junit.jupiter.api.Assertions; // or static import Assertions.assertEquals
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;
/**
 *
 * @author SUCHIT
 */
// UserControllerIntegrationTest.java

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application-test.yml")
@Testcontainers
class UserControllerIntegrationTest {
    
@Autowired
    private TestRestTemplate restTemplate;
    
    @Autowired
    private UserRepository userRepository;
    
    @LocalServerPort
    private int port;
    
    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }
    
    @Test
    void testUserRegistrationLoginAndList() {
        // 1. Register User
        RegisterRequest registerReq = new RegisterRequest();
        registerReq.setUsername("testuser");
        registerReq.setPassword("password123");
        registerReq.setEmail("test@example.com");
        registerReq.setRoleId(2L); // USER role
        
        ResponseEntity<UserResponse> registerResponse = 
            restTemplate.postForEntity("/api/auth/register", registerReq, UserResponse.class);
        
        assertEquals(HttpStatus.OK, registerResponse.getStatusCode());
        assertNotNull(registerResponse.getBody().getId());
        
        // 2. Login
        LoginRequest loginReq = new LoginRequest();
        loginReq.setUsername("testuser");
        loginReq.setPassword("password123");
        
        ResponseEntity<LoginResponse> loginResponse = 
            restTemplate.postForEntity("/api/auth/login", loginReq, LoginResponse.class);
        
        assertEquals(HttpStatus.OK, loginResponse.getStatusCode());
        String token = loginResponse.getBody().getToken();
        assertNotNull(token);
        
        // 3. Set Authorization Header for protected endpoints
        restTemplate.getRestTemplate().getInterceptors().add((request, body, execution) -> {
            request.getHeaders().add("Authorization", "Bearer " + token);
            return execution.execute(request, body);
        });
        
        // 4. List Users (Pagination)
        ResponseEntity<Page<UserResponse>> usersResponse = restTemplate.exchange(
            "/api/users?page=0&size=10", 
            HttpMethod.GET, 
            null, 
            new ParameterizedTypeReference<Page<UserResponse>>() {}
        );
        
        assertEquals(HttpStatus.OK, usersResponse.getStatusCode());
        assertEquals(1, usersResponse.getBody().getTotalElements());
        
        // 5. Get Single User
        Long userId = registerResponse.getBody().getId();
        ResponseEntity<UserResponse> userResponse = restTemplate.getForEntity("/api/users/" + userId, UserResponse.class);
        assertEquals(HttpStatus.OK, userResponse.getStatusCode());
    }
    
    @Test
    void testUnauthorizedAccess() {
        ResponseEntity<String> response = restTemplate.getForEntity("/api/users", String.class);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }
}

