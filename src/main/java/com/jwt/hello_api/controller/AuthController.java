package com.jwt.hello_api.controller;

import com.jwt.hello_api.security.request.LoginRequest;
import com.jwt.hello_api.security.response.LoginResponse;
import com.jwt.hello_api.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req){
        if(!"sahasra".equals(req.getUsername()) || !"pass123".equals(req.getPassword()))
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        String token = jwtUtils.generateTokenFromUsername(req.getUsername());
        return ResponseEntity.ok(new LoginResponse(token));
    }


}
