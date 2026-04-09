package com.inventra.inventra.service;
import com.inventra.inventra.dto.ApiResponse;
import com.inventra.inventra.model.*;
import com.inventra.inventra.repository.AlertRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor @Slf4j
public class AlertService {
    private final AlertRepository alertRepository;
    private final AlertValidationService alertValidationService;
    private final NotificationService notificationService;

    public void evaluateStockAlert(Product product) {
        if (!alertValidationService.validateProductForAlert(product).equals("VALID")) return;
        if (product.getStockQuantity()<=0) createAlert(product, AlertType.OUT_OF_STOCK, AlertSeverity.HIGH);
        else if (product.getStockQuantity()<product.getMinStockLevel()) createAlert(product, AlertType.LOW_STOCK, AlertSeverity.MEDIUM);
        else {
            alertRepository.findByProductId(product.getId()).stream()
                    .filter(a->a.getStatus()==AlertStatus.ACTIVE)
                    .forEach(a->{ a.setStatus(AlertStatus.RESOLVED); a.setResolvedDate(LocalDateTime.now()); alertRepository.save(a); });
        }
    }
    private void createAlert(Product product, AlertType type, AlertSeverity severity) {
        if (alertRepository.existsByProductIdAndAlertTypeAndStatus(product.getId(), type, AlertStatus.ACTIVE)) return;
        String msg = type==AlertType.OUT_OF_STOCK
                ? "Product '"+product.getName()+"' is OUT OF STOCK."
                : "Product '"+product.getName()+"' low stock ("+product.getStockQuantity()+" units).";
        Alert alert = Alert.builder().productId(product.getId()).productName(product.getName())
                .alertType(type).severity(severity).message(msg)
                .status(AlertStatus.ACTIVE).createdDate(LocalDateTime.now()).build();
        alertRepository.save(alert);
        notificationService.sendAlert(alert, null);
    }
    public ApiResponse<List<Alert>> getFilteredAlerts(String alertType, String severity, Long productId, String status) {
        List<Alert> alerts = alertRepository.findAll();
        if (alertType!=null&&!alertType.isBlank()) alerts=alerts.stream().filter(a->a.getAlertType().name().equalsIgnoreCase(alertType)).collect(Collectors.toList());
        if (severity!=null&&!severity.isBlank()) alerts=alerts.stream().filter(a->a.getSeverity().name().equalsIgnoreCase(severity)).collect(Collectors.toList());
        if (productId!=null) alerts=alerts.stream().filter(a->a.getProductId().equals(productId)).collect(Collectors.toList());
        if (status!=null&&!status.isBlank()) alerts=alerts.stream().filter(a->a.getStatus().name().equalsIgnoreCase(status)).collect(Collectors.toList());
        return ApiResponse.success("Alerts fetched", alerts);
    }
    public ApiResponse<String> resolveAlert(Long id) {
        Alert a = alertRepository.findById(id).orElse(null);
        if (a==null) return ApiResponse.error("Alert not found");
        a.setStatus(AlertStatus.RESOLVED); a.setResolvedDate(LocalDateTime.now()); alertRepository.save(a);
        return ApiResponse.success("Alert resolved", null);
    }
    public ApiResponse<List<Alert>> getActiveAlerts() { return ApiResponse.success("Active", alertRepository.findByStatus(AlertStatus.ACTIVE)); }
}