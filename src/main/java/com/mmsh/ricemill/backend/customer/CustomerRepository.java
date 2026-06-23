package com.mmsh.ricemill.backend.customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID>{
    List<Customer> findCustomersByCompanyId(UUID companyId);

    Optional<Customer> findCustomerByEmail(String email);
}
