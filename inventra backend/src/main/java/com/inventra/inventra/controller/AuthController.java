package com.inventra.inventra.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventra.inventra.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService service;

    // Forgot
    @PostMapping("/forgot")
    public ResponseEntity<String> forgot(
            @RequestBody Map<String,String> data){

        String email = data.get("email");

        return ResponseEntity.ok(
                service.forgotPassword(email)
        );
    }

    // Reset
    @PostMapping("/reset")
    public ResponseEntity<String> reset(
            @RequestBody Map<String,String> data){

        String token = data.get("token");
        String pass = data.get("password");

        return ResponseEntity.ok(
                service.resetPassword(token,pass)
        );
    }
}
