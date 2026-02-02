/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Service;

import com.Suchitkumar.Java.Secure.Management.Api.DTO.LoginResponse;
import com.Suchitkumar.Java.Secure.Management.Api.Entity.Role;
import com.Suchitkumar.Java.Secure.Management.Api.Entity.User;
import com.Suchitkumar.Java.Secure.Management.Api.Repository.RoleRepository;
import com.Suchitkumar.Java.Secure.Management.Api.Repository.UserRepository;
import com.Suchitkumar.Java.Secure.Management.Api.DTO.LoginRequest;
import com.Suchitkumar.Java.Secure.Management.Api.Security.JwtTokenService;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

/**
 *
 * @author SUCHIT
 */
// AuthServiceTest.java
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private RoleRepository roleRepository;
    
    @Mock
    private PasswordEncoder passwordEncoder;
    
    @Mock
    private JwtTokenService jwtTokenService;
    
    @InjectMocks
    private AuthService authService;
    
    @Test
    void successfulLogin() {
        // Given
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        mockUser.setRole(new Role(2L, "USER"));
        
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("password123", mockUser.getPassword())).thenReturn(true);
        when(jwtTokenService.generateToken(mockUser)).thenReturn("mock-jwt-token");
        
        // When
        LoginResponse response = authService.login(new LoginRequest("testuser", "password123"));
        
        // Then
        assertEquals("mock-jwt-token", response.getToken());
        assertEquals("testuser", response.getUsername());
        assertEquals("USER", response.getRole());
        verify(userRepository).findByUsername("testuser");
    }
    
    @Test
    void loginInvalidCredentials() {
        User mockUser = new User();
        mockUser.setUsername("testuser");
        
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("wrong", mockUser.getPassword())).thenReturn(false);
        
        assertThrows(RuntimeException.class, 
            () -> authService.login(new LoginRequest("testuser", "wrong")));
    }
}
