package com.mmsh.ricemill.backend.auth;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    
    private final AuthService authService; // Handles password verification and JWT generation
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthController(AuthService authService, UserRepository userRepository, CompanyRepository companyRepository, PasswordEncoder passwordEncoder){
        this.authService = authService;
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        // 1. Verify credentials against your database
        User user = authService.authenticate(request.getEmail(), request.getPassword());
        
        if (user != null) {
            // 2. Generate a token containing the username and companyId
            String jwtToken = authService.generateToken(user.getUsername(), user.getCompanyId().toString(), user.getRole());
            
            // 3. Return it cleanly to Svelte
            return ResponseEntity.ok(new LoginResponse("Success", jwtToken, user.getUsername(), user.getUserId().toString(), user.getCompanyId().toString(), user.getRole()));
        }
        
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                             .body(new LoginResponse("Error", "", "", "", "", ""));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request){
        Optional<User> user = userRepository.findByUsername(request.getUsername());
        if(user.isPresent()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new RegisterResponse("Error", "Username already exists"));
        }else{
            Optional<Company> company = companyRepository.findByCompanyName(request.getCompanyName());
            if(company.isPresent()){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new RegisterResponse("Error", "Company Name already exists"));
            }else{
                Company newCompany = companyRepository.save(new Company(UUID.randomUUID(), request.getCompanyName(), request.getPhone(), request.getPhone(), request.getPhone(), request.getAddress()));
                userRepository.save(new User(UUID.randomUUID(), request.getUsername(), request.getEmail(), request.getPhone(), request.getAddress(), passwordEncoder.encode(request.getPassword()), newCompany.getCompanyId(), "admin"));
                return ResponseEntity.ok(new RegisterResponse("Success", "Registered successfully"));
            }
            

        }

    }
}