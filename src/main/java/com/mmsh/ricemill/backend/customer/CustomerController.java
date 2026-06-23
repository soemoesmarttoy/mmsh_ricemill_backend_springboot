package com.mmsh.ricemill.backend.customer;

import java.lang.module.ResolutionException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;
    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }
    @GetMapping
    public ResponseEntity<List<Customer>> getCustomers(@RequestParam String companyId){
        return ResponseEntity.ok(customerService.findCustomersByCompanyId(UUID.fromString(companyId)));
    }
    @PostMapping
    public ResponseEntity<?> create(@RequestParam String companyId,@RequestBody CreateCustomerRequest createCustomerRequest) {
        if(createCustomerRequest.getEmail() == null){
            createCustomerRequest.setEmail(createCustomerRequest.getName() + "@gmail.com");
            createCustomerRequest.setAddress("no address");
            createCustomerRequest.setPhone("no phone");
            createCustomerRequest.setCompanyId(UUID.fromString(companyId));
        }
        Optional<Customer> customerExist = customerService.findCustomerByEmail(createCustomerRequest.getEmail());
        
        if (customerExist.isEmpty()) {
            Customer customer = new Customer(
                createCustomerRequest.getName(), 
                createCustomerRequest.getEmail(),
                createCustomerRequest.getPhone(), 
                createCustomerRequest.getAddress(), 
                createCustomerRequest.getCompanyId()
            );        
            Customer savedCustomer = customerService.save(customer);        
            return ResponseEntity.ok(savedCustomer);        
        } else {
            return ResponseEntity.badRequest().body("Error: A customer with this email already exists.");
        }
    }
}
