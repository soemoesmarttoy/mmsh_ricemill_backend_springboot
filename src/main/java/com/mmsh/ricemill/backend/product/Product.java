package com.mmsh.ricemill.backend.product;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Product {
    @Id
    private UUID id;
    private String name;
    private String category1;
    private String category2;
    private String category3;
    private String category4;
    private UUID companyId;
    public Product(){

    }
    public Product(String name, String cat1, String cat2, String cat3, String cat4, UUID companyId){
        this.id = UUID.randomUUID();
        this.name = name;
        this.category1 = cat1;
        this.category2 = cat2;
        this.category3 = cat3;
        this.category4 = cat4;
        this.companyId = companyId;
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
    public String getCategory1() {
        return category1;
    }
    public void setCategory1(String category1) {
        this.category1 = category1;
    }
    public String getCategory2() {
        return category2;
    }
    public void setCategory2(String category2) {
        this.category2 = category2;
    }
    public String getCategory3() {
        return category3;
    }
    public void setCategory3(String category3) {
        this.category3 = category3;
    }
    public String getCategory4() {
        return category4;
    }
    public void setCategory4(String category4) {
        this.category4 = category4;
    }
    
    
}
