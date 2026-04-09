package com.inventra.inventra.controller;
import com.inventra.inventra.dto.*;
import com.inventra.inventra.model.Product;
import com.inventra.inventra.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/products")
@RequiredArgsConstructor @CrossOrigin(origins="*")
public class ProductController {
    private final ProductService productService;

    @GetMapping public ResponseEntity<ApiResponse<List<Product>>> getAll() { return ResponseEntity.ok(productService.getAllProducts()); }
    @GetMapping("/{id}") public ResponseEntity<ApiResponse<Product>> getById(@PathVariable Long id) { return ResponseEntity.ok(productService.getProductById(id)); }
    @GetMapping("/search") public ResponseEntity<ApiResponse<List<Product>>> search(@RequestParam String name) { return ResponseEntity.ok(productService.searchProducts(name)); }
    @GetMapping("/low-stock") public ResponseEntity<ApiResponse<List<Product>>> lowStock() { return ResponseEntity.ok(productService.getLowStockProducts()); }
    @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<Product>> add(@RequestBody Product p) { return ResponseEntity.ok(productService.addProduct(p)); }
    @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<Product>> update(@PathVariable Long id, @RequestBody Product p) { return ResponseEntity.ok(productService.updateProduct(id, p)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) { return ResponseEntity.ok(productService.deleteProduct(id)); }
    @PostMapping("/{id}/stock-in") public ResponseEntity<ApiResponse<Product>> stockIn(@PathVariable Long id, @RequestBody StockRequest req, Authentication auth) { return ResponseEntity.ok(productService.stockIn(id, req, auth.getName())); }
    @PostMapping("/{id}/stock-out") public ResponseEntity<ApiResponse<Product>> stockOut(@PathVariable Long id, @RequestBody StockRequest req, Authentication auth) { return ResponseEntity.ok(productService.stockOut(id, req, auth.getName())); }
}