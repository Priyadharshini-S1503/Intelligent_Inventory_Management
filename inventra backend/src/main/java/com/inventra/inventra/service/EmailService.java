package com.inventra.inventra.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendResetMail(String email,String token){

        String link =
                "http://localhost:5500/reset.html?token=" + token;

        SimpleMailMessage msg = new SimpleMailMessage();

        msg.setTo(email);
        msg.setSubject("Inventra Password Reset");

        msg.setText(
                "Click below link to reset password:\n\n" +
                        link
        );

        mailSender.send(msg);
    }
}
