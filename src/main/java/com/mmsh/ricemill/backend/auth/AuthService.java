package com.mmsh.ricemill.backend.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mmsh.ricemill.backend.security.JwtProvider;
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtProvider jwtProvider){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;            
        this.jwtProvider = jwtProvider;
    }

    public User authenticate(String email, String password) {
        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("Invalid email or password"));
        if(!passwordEncoder.matches(password, user.getPassword())){
            throw new RuntimeException("Invalid username or password");
        }
        return user;
    }

    public String generateToken(String email, String companyId, String role) {
       return jwtProvider.generateToken(email, companyId, role);
    }

}
