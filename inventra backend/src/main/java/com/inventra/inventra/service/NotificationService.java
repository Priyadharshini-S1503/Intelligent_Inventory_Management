package com.inventra.inventra.service;
import com.inventra.inventra.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor @Slf4j
public class NotificationService {
    private final EmailService emailService;

    public void sendAlert(Alert alert, String adminEmail) {
        log.info("ALERT [{}][{}]: {}", alert.getSeverity(), alert.getAlertType(), alert.getMessage());
        if (alert.getSeverity()==AlertSeverity.HIGH && adminEmail!=null)
            emailService.sendAlertNotification(adminEmail,
                    "[INVENTRA] "+alert.getAlertType()+" - "+alert.getProductName(),
                    "Type: "+alert.getAlertType()+"\nProduct: "+alert.getProductName()+"\nMsg: "+alert.getMessage());
    }
}