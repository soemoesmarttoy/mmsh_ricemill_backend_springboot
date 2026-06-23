package com.mmsh.ricemill.backend.product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID>{
    Optional<Product> findByNameAndCompanyId(String name, UUID companyId);
    List<Product> findAllByCompanyId(UUID companyId);
}
