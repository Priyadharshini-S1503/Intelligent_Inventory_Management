package com.inventra.inventra.service;
import com.inventra.inventra.dto.*;
import com.inventra.inventra.model.*;
import com.inventra.inventra.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
public class ReportService {
    private final ProductRepository productRepository;
    private final TransactionRepository transactionRepository;
    private final ReportRepository reportRepository;
    private final AnalyticsService analyticsService;
    private final RecommendationService recommendationService;

    public ApiResponse<Map<String,Object>> generateReport(ReportRequest req, String by) {
        if (req.getReportType()==null||req.getReportType().isBlank()) return ApiResponse.error("Report type required");
        if (req.getStartDate()!=null&&req.getEndDate()!=null&&req.getStartDate().isAfter(req.getEndDate())) return ApiResponse.error("Invalid date range");
        List<Product> products = productRepository.findAll();
        List<Transaction> transactions = transactionRepository.findAll();
        if (req.getProductId()!=null) {
            transactions=transactions.stream().filter(t->t.getProductId().equals(req.getProductId())).collect(Collectors.toList());
            products=products.stream().filter(p->p.getId().equals(req.getProductId())).collect(Collectors.toList());
        }
        if (req.getCategory()!=null&&!req.getCategory().isBlank())
            products=products.stream().filter(p->p.getCategory().equalsIgnoreCase(req.getCategory())).collect(Collectors.toList());
        if (req.getStartDate()!=null&&req.getEndDate()!=null) {
            LocalDateTime s=req.getStartDate(), e=req.getEndDate();
            transactions=transactions.stream().filter(t->!t.getTransactionDate().isBefore(s)&&!t.getTransactionDate().isAfter(e)).collect(Collectors.toList());
        }
        Map<String,Object> analytics = analyticsService.analyzeInventory(products, transactions);
        List<String> recommendations = recommendationService.generateRecommendations(analytics);
        Map<String,Object> result = new LinkedHashMap<>();
        result.put("reportType", req.getReportType()); result.put("generatedDate", LocalDateTime.now().toString());
        result.put("generatedBy", by); result.put("analytics", analytics);
        result.put("recommendations", recommendations); result.put("transactions", transactions);
        reportRepository.save(Report.builder().reportType(req.getReportType()).generatedDate(LocalDateTime.now())
                .generatedBy(by).filtersApplied(req.toString()).dataSummary(analytics.toString()).build());
        return ApiResponse.success("Report generated", result);
    }
    public ApiResponse<List<Report>> getAllReports() { return ApiResponse.success("OK", reportRepository.findAll()); }
}