package com.inventra.inventra.controller;

import com.inventra.inventra.dto.ApiResponse;
import com.inventra.inventra.model.Transaction;
import com.inventra.inventra.service.TransactionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService transactionService;

    // ✅ Constructor (instead of Lombok)
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Transaction>>> getAll() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<Transaction>>> filter(
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) String transactionType,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(required = false) String performedBy,
            @RequestParam(required = false) Integer minQuantity) {

        return ResponseEntity.ok(
                transactionService.getFilteredTransactions(
                        productId, transactionType, startDate, endDate, performedBy, minQuantity
                )
        );
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<List<Transaction>>> byProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(transactionService.getByProduct(productId));
    }
}