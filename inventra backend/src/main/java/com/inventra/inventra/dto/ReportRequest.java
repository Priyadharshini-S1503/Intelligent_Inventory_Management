package com.inventra.inventra.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class ReportRequest {
    private String reportType;
    private LocalDateTime startDate, endDate;
    private Long productId;
    private String category, transactionType;
}