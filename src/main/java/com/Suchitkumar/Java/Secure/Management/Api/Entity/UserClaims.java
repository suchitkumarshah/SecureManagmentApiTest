/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Suchitkumar.Java.Secure.Management.Api.Entity;

/**
 *
 * @author SUCHIT
 */
 public class UserClaims {

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public Long getRoleId() {
        return roleId;
    }

    public String getRoleName() {
        return roleName;
    }
        private final Long userId;
        private final String username;
        private final Long roleId;
        private final String roleName;
        
        public UserClaims(Long userId, String username, Long roleId, String roleName) {
            this.userId = userId;
            this.username = username;
            this.roleId = roleId;
            this.roleName = roleName;
        }
        // getters...
    }