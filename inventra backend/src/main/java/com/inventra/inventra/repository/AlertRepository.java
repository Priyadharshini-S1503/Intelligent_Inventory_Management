package com.inventra.inventra.repository;
import com.inventra.inventra.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByStatus(AlertStatus status);
    List<Alert> findByProductId(Long productId);
    boolean existsByProductIdAndAlertTypeAndStatus(Long productId, AlertType alertType, AlertStatus status);
}