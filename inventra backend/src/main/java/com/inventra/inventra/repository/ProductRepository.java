package com.inventra.inventra.repository;
import com.inventra.inventra.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);
    boolean existsBySku(String sku);
    List<Product> findByStatus(ProductStatus status);
    List<Product> findByNameContainingIgnoreCase(String name);
    @Query("SELECT p FROM Product p WHERE p.stockQuantity<=p.minStockLevel AND p.status='ACTIVE'")
    List<Product> findLowStockProducts();
    @Query("SELECT p FROM Product p WHERE p.stockQuantity=0 AND p.status='ACTIVE'")
    List<Product> findOutOfStockProducts();
}