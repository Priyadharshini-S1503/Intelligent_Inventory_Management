package com.inventra.inventra.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="reports")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Report {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="report_type",nullable=false) private String reportType;
    @Column(name="generated_date") @Builder.Default private LocalDateTime generatedDate = LocalDateTime.now();
    @Column(name="filters_applied",columnDefinition="TEXT") private String filtersApplied;
    @Column(name="data_summary",columnDefinition="TEXT") private String dataSummary;
    @Column(name="generated_by") private String generatedBy;
}