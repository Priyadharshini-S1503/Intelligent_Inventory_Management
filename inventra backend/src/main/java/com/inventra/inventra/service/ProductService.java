package com.inventra.inventra.service;
import com.inventra.inventra.dto.*;
import com.inventra.inventra.model.*;
import com.inventra.inventra.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductValidationService validationService;
    private final TransactionService transactionService;
    private final AlertService alertService;

    public ApiResponse<Product> addProduct(Product product) {
        String v = validationService.validateNewProduct(product);
        if (!v.equals("VALID")) return ApiResponse.error(v);
        return ApiResponse.success("Product added", productRepository.save(product));
    }
    public ApiResponse<List<Product>> getAllProducts() { return ApiResponse.success("OK", productRepository.findAll()); }
    public ApiResponse<Product> getProductById(Long id) {
        return productRepository.findById(id).map(p->ApiResponse.success("Found",p)).orElse(ApiResponse.error("Not found")); }
    public ApiResponse<Product> updateProduct(Long id, Product u) {
        Product p = productRepository.findById(id).orElse(null);
        if (p==null) return ApiResponse.error("Product not found");
        p.setName(u.getName()); p.setCategory(u.getCategory()); p.setSupplier(u.getSupplier());
        p.setUnitPrice(u.getUnitPrice()); p.setMinStockLevel(u.getMinStockLevel());
        p.setDescription(u.getDescription()); p.setStatus(u.getStatus());
        return ApiResponse.success("Updated", productRepository.save(p));
    }
    public ApiResponse<String> deleteProduct(Long id) {
        if (!productRepository.existsById(id)) return ApiResponse.error("Not found");
        productRepository.deleteById(id); return ApiResponse.success("Deleted", null);
    }
    public ApiResponse<Product> stockIn(Long id, StockRequest req, String by) {
        Product p = productRepository.findById(id).orElse(null);
        String v = validationService.validateStockIn(p, req.getQuantity());
        if (!v.equals("VALID")) return ApiResponse.error(v);
        p.setStockQuantity(p.getStockQuantity()+req.getQuantity()); productRepository.save(p);
        transactionService.log(TransactionType.STOCK_IN, p, req.getQuantity(), by, req.getNotes());
        alertService.evaluateStockAlert(p);
        return ApiResponse.success("Stock updated. New qty: "+p.getStockQuantity(), p);
    }
    public ApiResponse<Product> stockOut(Long id, StockRequest req, String by) {
        Product p = productRepository.findById(id).orElse(null);
        String v = validationService.validateStockOut(p, req.getQuantity());
        if (!v.equals("VALID")) return ApiResponse.error(v);
        p.setStockQuantity(p.getStockQuantity()-req.getQuantity()); productRepository.save(p);
        transactionService.log(TransactionType.STOCK_OUT, p, req.getQuantity(), by, req.getNotes());
        alertService.evaluateStockAlert(p);
        return ApiResponse.success("Stock updated. New qty: "+p.getStockQuantity(), p);
    }
    public ApiResponse<List<Product>> getLowStockProducts() { return ApiResponse.success("Low stock", productRepository.findLowStockProducts()); }
    public ApiResponse<List<Product>> searchProducts(String name) { return ApiResponse.success("Results", productRepository.findByNameContainingIgnoreCase(name)); }
}