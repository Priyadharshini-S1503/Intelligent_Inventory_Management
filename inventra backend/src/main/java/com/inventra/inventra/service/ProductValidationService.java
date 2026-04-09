package com.inventra.inventra.service;
import com.inventra.inventra.model.*;
import com.inventra.inventra.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class ProductValidationService {
    private final ProductRepository productRepository;

    public String validateNewProduct(Product p) {
        if (p.getSku()==null||p.getSku().isBlank()) return "SKU is mandatory";
        if (productRepository.existsBySku(p.getSku())) return "Duplicate SKU: "+p.getSku();
        if (p.getName()==null||p.getName().isBlank()) return "Name is mandatory";
        if (p.getUnitPrice()==null||p.getUnitPrice().doubleValue()<=0) return "Price must be > 0";
        if (p.getMinStockLevel()!=null&&p.getMinStockLevel()<0) return "Min stock cannot be negative";
        if (p.getCategory()==null||p.getCategory().isBlank()) return "Category required";
        return "VALID";
    }
    public String validateStockIn(Product p, Integer qty) {
        if (p==null) return "Product not found";
        if (p.getStatus()!=ProductStatus.ACTIVE) return "Product is inactive";
        if (qty==null||qty<=0) return "Quantity must be > 0";
        return "VALID";
    }
    public String validateStockOut(Product p, Integer qty) {
        if (p==null) return "Product not found";
        if (p.getStatus()!=ProductStatus.ACTIVE) return "Product is inactive";
        if (qty==null||qty<=0) return "Quantity must be > 0";
        if (p.getStockQuantity()<qty) return "Insufficient stock. Available: "+p.getStockQuantity();
        return "VALID";
    }
}