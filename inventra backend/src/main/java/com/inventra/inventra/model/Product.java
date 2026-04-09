package com.inventra.inventra.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name="products")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true,nullable=false)  private String sku;
    @Column(nullable=false)              private String name;
    @Column(columnDefinition="TEXT")     private String description;
    @Column(nullable=false)              private String category;
    private String supplier;
    @Column(name="unit_price",nullable=false,precision=10,scale=2) private BigDecimal unitPrice;
    @Column(name="stock_quantity",nullable=false) @Builder.Default private Integer stockQuantity = 0;
    @Column(name="min_stock_level",nullable=false) @Builder.Default private Integer minStockLevel = 10;
    @Enumerated(EnumType.STRING) @Column(nullable=false)
    @Builder.Default private ProductStatus status = ProductStatus.ACTIVE;
    @Column(name="created_at") @Builder.Default private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
    @PreUpdate public void preUpdate() { this.updatedAt = LocalDateTime.now(); }
}