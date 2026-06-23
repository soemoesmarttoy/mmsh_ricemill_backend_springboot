package com.mmsh.ricemill.backend.home;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/home")
@CrossOrigin(origins = "http://localhost:5173")
public class HomeController {
    @GetMapping("/hello")
    public ResponseEntity<String> register(){
        return ResponseEntity.ok("hello");
    }
}
