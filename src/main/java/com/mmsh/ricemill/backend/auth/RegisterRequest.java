package com.mmsh.ricemill.backend.auth;

public class RegisterRequest {
    private final String username;
    private final String email;
    private final String phone;
    private final String address;
    private final String companyName;
    private final String password;
    public RegisterRequest(String username, String email, String phone, String address, String companyName,
            String password) {
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.companyName = companyName;
        this.password = password;
    }
    public String getUsername() {
        return username;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    public String getAddress() {
        return address;
    }
    public String getCompanyName() {
        return companyName;
    }
    public String getPassword() {
        return password;
    }
    
    
}
