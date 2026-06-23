package com.mmsh.ricemill.backend.product;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Product {
    @Id
    private UUID id;
    private String name;
    private UUID companyId;
    public Product(){

    }
    public Product(String name, UUID companyId){
        this.id = UUID.randomUUID();
        this.name = name;
        this.companyId = companyId;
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
    public UUID getCompanyId() {
        return companyId;
    }
    public void setCompanyId(UUID companyId) {
        this.companyId = companyId;
    }
    
}
