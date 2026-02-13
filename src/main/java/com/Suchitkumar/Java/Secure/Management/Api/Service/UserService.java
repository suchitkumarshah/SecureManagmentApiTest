/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Service;

/**
 *
 * @author SUCHIT
 */
import com.Suchitkumar.Java.Secure.Management.Api.DTO.UserResponse;
import com.Suchitkumar.Java.Secure.Management.Api.Entity.User;
import com.Suchitkumar.Java.Secure.Management.Api.Repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TokenService tokenService;
    
    @Autowired
    private UserResponse toReponse;
    
    public Page<UserResponse> getUsers(String username, String email, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findUsersWithFilters(username, email, pageable)
                .map(this::convertToResponse);
    }
    public UserResponse updateProfileImage(Long userId, byte[] imageBytes) {
    if (imageBytes.length > 1048576) {
        throw new RuntimeException("Image size exceeds 1MB limit");
    }
    
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found: " + userId));
    
    user.setProfileImage(imageBytes);
    userRepository.save(user);
    return toResponse(user);
}

    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return convertToResponse(user);
    }
    
    
    
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        return response;
    }

    private UserResponse toResponse(User user) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
 

}

