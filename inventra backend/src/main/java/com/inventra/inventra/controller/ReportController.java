package com.inventra.inventra.controller;
import com.inventra.inventra.dto.*;
import com.inventra.inventra.model.Report;
import com.inventra.inventra.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/reports")
@RequiredArgsConstructor @CrossOrigin(origins="*")
public class ReportController {
    private final ReportService reportService;

    @PostMapping("/generate") public ResponseEntity<ApiResponse<Map<String,Object>>> generate(@RequestBody ReportRequest req, Authentication auth) { return ResponseEntity.ok(reportService.generateReport(req, auth.getName())); }
    @GetMapping public ResponseEntity<ApiResponse<List<Report>>> getAll() { return ResponseEntity.ok(reportService.getAllReports()); }
}