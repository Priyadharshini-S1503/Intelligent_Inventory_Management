package com.inventra.inventra.controller;
import com.inventra.inventra.dto.ApiResponse;
import com.inventra.inventra.model.Alert;
import com.inventra.inventra.service.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/alerts")
@RequiredArgsConstructor @CrossOrigin(origins="*")
public class AlertController {
    private final AlertService alertService;

    @GetMapping public ResponseEntity<ApiResponse<List<Alert>>> getAlerts(@RequestParam(required=false) String alertType, @RequestParam(required=false) String severity, @RequestParam(required=false) Long productId, @RequestParam(required=false) String status) { return ResponseEntity.ok(alertService.getFilteredAlerts(alertType, severity, productId, status)); }
    @GetMapping("/active") public ResponseEntity<ApiResponse<List<Alert>>> getActive() { return ResponseEntity.ok(alertService.getActiveAlerts()); }
    @PutMapping("/{id}/resolve") public ResponseEntity<ApiResponse<String>> resolve(@PathVariable Long id) { return ResponseEntity.ok(alertService.resolveAlert(id)); }
}