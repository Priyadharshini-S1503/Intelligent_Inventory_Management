package com.inventra.inventra.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventra.inventra.model.User;
import com.inventra.inventra.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private EmailService emailService;

    // Forgot password
    public String forgotPassword(String email){

        User user = repo.findByEmail(email);

        if(user == null){
            return "Email not found";
        }

        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        repo.save(user);

        emailService.sendResetMail(email, token);

        return "Reset link sent";
    }

    // Reset password
    public String resetPassword(String token,String newPass){

        User user = repo.findByResetToken(token);

        if(user == null){
            return "Invalid token";
        }

        user.setPassword(newPass);
        user.setResetToken(null);

        repo.save(user);

        return "Password updated";
    }
}
