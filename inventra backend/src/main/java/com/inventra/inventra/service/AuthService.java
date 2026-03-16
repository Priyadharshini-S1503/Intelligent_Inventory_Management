package com.inventra.inventra.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.inventra.inventra.model.User;
import com.inventra.inventra.repository.UserRepository;
import com.inventra.inventra.security.JWTUtility;

@Service
public class AuthService {

    @Autowired
    UserRepository repo;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JWTUtility jwt;

    public String register(User u){

        if(repo.findByUsername(u.getUsername()).isPresent())
            return "User Exists";

        u.setPassword(encoder.encode(u.getPassword()));

        repo.save(u);

        return "Registered";
    }

    public String login(String u,String p){

        User user=repo.findByUsername(u).orElse(null);

        if(user==null) return "Invalid User";

        if(!encoder.matches(p,user.getPassword()))
            return "Wrong Password";

        return jwt.generateToken(u,user.getRole().name());
    }
}