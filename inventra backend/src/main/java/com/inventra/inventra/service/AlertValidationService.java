package com.inventra.inventra.service;
import com.inventra.inventra.model.*;
import org.springframework.stereotype.Service;

@Service
public class AlertValidationService {
    public String validateProductForAlert(Product p) {
        if (p==null) return "Invalid product";
        if (p.getStatus()!=ProductStatus.ACTIVE) return "Inactive product";
        if (p.getMinStockLevel()<0) return "Invalid stock threshold";
        return "VALID";
    }
}