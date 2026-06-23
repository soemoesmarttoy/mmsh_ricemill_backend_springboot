package com.mmsh.ricemill.backend.auth;

public class LoginResponse {
    private final String status;
    private final String authToken;
    private final String username;
    private final String userId;
    private final String companyId;
    private final String role;
    public LoginResponse(String status, String authToken, String username, String userId, String companyId, String role) {
        this.status = status;
        this.authToken = authToken;
        this.username = username;
        this.userId = userId;
        this.companyId = companyId;
        this.role = role;
    }
    public String getStatus() {
        return status;
    }
    public String getAuthToken(){
        return authToken;
    }
    public String getUsername() {
        return username;
    }
    public String getUserId() {
        return userId;
    }
    public String getCompanyId() {
        return companyId;
    }
    public String getRole() {
        return role;
    }

    
}
