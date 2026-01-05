package com.moneysack.dto;

import java.io.Serializable;
import java.util.Date;

public class UserDTO implements Serializable {
    private Integer userId;
    private String username;
    private String email;
    private String fullName;
    private Date createdAt;
    
    public UserDTO() {}
    
    public UserDTO(Integer userId, String username, String email, String fullName, Date createdAt) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}