package com.inventra.inventra.service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor @Slf4j
public class EmailService {
    private final JavaMailSender mailSender;
    @Value("${spring.mail.username}") private String fromEmail;

    public void sendResetLink(String to, String token) {
        try {
            String link = "http://localhost:63342/inventra-frontend/src/reset-password.html?token=" + token;
            SimpleMailMessage m = new SimpleMailMessage();
            m.setFrom(fromEmail); m.setTo(to);
            m.setSubject("Inventra - Password Reset");
            m.setText("Click to reset:\n" + link + "\n\nExpires in 1 hour.");
            mailSender.send(m);
        } catch (Exception e) { log.error("Email failed: {}", e.getMessage()); }
    }

    public void sendAlertNotification(String to, String subject, String body) {
        try {
            SimpleMailMessage m = new SimpleMailMessage();
            m.setFrom(fromEmail); m.setTo(to); m.setSubject(subject); m.setText(body);
            mailSender.send(m);
        } catch (Exception e) { log.error("Alert mail failed: {}", e.getMessage()); }
    }
}