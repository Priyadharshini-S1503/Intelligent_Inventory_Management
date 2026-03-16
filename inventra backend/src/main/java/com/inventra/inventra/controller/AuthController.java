package com.inventra.inventra.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.inventra.inventra.model.User;
import com.inventra.inventra.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody User u){
        return service.register(u);
    }

    @PostMapping("/login")
    public String login(@RequestBody User u){
        return service.login(u.getUsername(),u.getPassword());
    }
}