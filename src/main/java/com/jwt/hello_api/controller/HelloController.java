package com.jwt.hello_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greet")
public class HelloController {

    @GetMapping("/hello")
    public ResponseEntity<String> get(Authentication auth){
        return ResponseEntity.ok("Hello, "+auth.getName()
                +"! Welcome to the Application Dashboard");
    }
}
