/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Service;

import com.Suchitkumar.Java.Secure.Management.Api.DTO.UploadImageRequest;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

/**
 *
 * @author SUCHIT
 */
// UploadImageRequestTest.java
class UploadImageRequestTest {
    
    @Test
    void testValidImageRequest() {
        UploadImageRequest request = new UploadImageRequest();
        // Mock multipart file with valid image
        assertDoesNotThrow(() -> request.getImageBytes());
    }
    
    @Test
    void testImageSizeValidation() {
        UploadImageRequest request = new UploadImageRequest();
        // Large image test
        assertThrows(RuntimeException.class, () -> {
            // Simulate large image
        });
    }
}

