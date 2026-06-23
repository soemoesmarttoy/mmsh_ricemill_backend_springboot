package com.mmsh.ricemill.backend.customer;

import java.util.UUID;

public class CreateCustomerRequest {
    private String name;
    private String email;
    private String phone;
    private String address;
    private UUID companyId;
    
    public CreateCustomerRequest(String name, String email, String phone, String address, UUID companyId) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.companyId = companyId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public UUID getCompanyId() {
        return companyId;
    }
    public void setCompanyId(UUID companyId) {
        this.companyId = companyId;
    }

}
