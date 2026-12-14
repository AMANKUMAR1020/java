package com.example.service1.controller.auth;

import com.example.service1.dto.LoginRequest;
import com.example.service1.dto.SignupRequest;
import com.example.service1.entity.User;
import com.example.service1.service.auth.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    AuthService authService;

    public AuthController(){
        authService = new AuthService();
    }

    @GetMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SignupRequest req){
        try {
            User user = authService.signin(req);
            return ResponseEntity.ok(Map.of(
                    "message","User registered successfully",
                    "user",user
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/login")
    public String login(@RequestBody LoginRequest req){
        return authService.login(req);
    }

}

