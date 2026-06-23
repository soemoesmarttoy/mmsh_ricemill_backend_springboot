package com.mmsh.ricemill.backend.customer;

import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mmsh.ricemill.backend.utils.BurmeseFontHelper;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Customer {
    @Id
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private UUID companyId;
    private String initials;
    public Customer(){}
    public Customer(String name, String email, String phone, String address, UUID companyId){
        this.id = UUID.randomUUID();
        this.name = BurmeseFontHelper.normalize(name);
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.companyId = companyId;
        this.initials = BurmeseFontHelper.generateInitials(this.name);
    }
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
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

   

    public String getInitials() {
        return initials;
    }
    public void setInitials(String initials) {
        this.initials = initials;
    }
}
