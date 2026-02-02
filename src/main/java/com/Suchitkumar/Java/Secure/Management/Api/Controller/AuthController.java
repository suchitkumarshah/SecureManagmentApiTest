/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Controller;

/**
 *
 * @author SUCHIT
 */
// controller/AuthController.java



import com.Suchitkumar.Java.Secure.Management.Api.DTO.LoginRequest;
import com.Suchitkumar.Java.Secure.Management.Api.DTO.LoginResponse;
import com.Suchitkumar.Java.Secure.Management.Api.DTO.RegisterRequest;
import com.Suchitkumar.Java.Secure.Management.Api.Entity.User;
import com.Suchitkumar.Java.Secure.Management.Api.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest request) {
        User user = authService.register(request);
        return ResponseEntity.ok(user);
    }
}

