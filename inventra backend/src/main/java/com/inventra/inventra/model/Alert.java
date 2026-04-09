package com.inventra.inventra.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="alerts")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Alert {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="product_id",nullable=false) private Long productId;
    @Column(name="product_name") private String productName;
    @Enumerated(EnumType.STRING) @Column(name="alert_type",nullable=false) private AlertType alertType;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private AlertSeverity severity;
    @Column(nullable=false) private String message;
    @Enumerated(EnumType.STRING) @Column(nullable=false)
    @Builder.Default private AlertStatus status = AlertStatus.ACTIVE;
    @Column(name="created_date") @Builder.Default private LocalDateTime createdDate = LocalDateTime.now();
    @Column(name="resolved_date") private LocalDateTime resolvedDate;
}