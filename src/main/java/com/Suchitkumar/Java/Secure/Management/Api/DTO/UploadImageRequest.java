/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.DTO;

/**
 *
 * @author SUCHIT
 */
// src/main/java/com/example/usermanagement/dto/UploadImageRequest.java


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.IOException;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UploadImageRequest {
    
    @NotNull(message = "Image file is required")
    private MultipartFile image;
    
    @Size(max = 1048576, message = "Image size must not exceed 1MB")
    private String imageBase64; // Alternative for base64 images
    
    private String contentType;
    
    public byte[] getImageBytes() {
        try {
            return image != null ? image.getBytes() : null;
        } catch (IOException e) {
            throw new RuntimeException("Failed to read image bytes", e);
        }
    }
}

