package com.inventra.inventra.service;
import com.inventra.inventra.dto.ApiResponse;
import com.inventra.inventra.model.*;
import com.inventra.inventra.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public void log(TransactionType type, Product product, Integer qty, String by, String notes) {
        if (product==null||qty==null||qty<=0) return;
        transactionRepository.save(Transaction.builder()
                .productId(product.getId()).productName(product.getName())
                .quantity(qty).transactionType(type).performedBy(by)
                .notes(notes).transactionDate(LocalDateTime.now()).build());
    }
    public ApiResponse<List<Transaction>> getAllTransactions() { return ApiResponse.success("OK", transactionRepository.findAll()); }
    public ApiResponse<List<Transaction>> getFilteredTransactions(Long productId, String type, LocalDateTime start, LocalDateTime end, String by, Integer minQty) {
        List<Transaction> r = transactionRepository.findAll();
        if (productId!=null) r=r.stream().filter(t->t.getProductId().equals(productId)).collect(Collectors.toList());
        if (type!=null&&!type.isBlank()) r=r.stream().filter(t->t.getTransactionType().name().equalsIgnoreCase(type)).collect(Collectors.toList());
        if (start!=null&&end!=null) r=r.stream().filter(t->!t.getTransactionDate().isBefore(start)&&!t.getTransactionDate().isAfter(end)).collect(Collectors.toList());
        if (by!=null&&!by.isBlank()) r=r.stream().filter(t->by.equalsIgnoreCase(t.getPerformedBy())).collect(Collectors.toList());
        if (minQty!=null) r=r.stream().filter(t->t.getQuantity()>=minQty).collect(Collectors.toList());
        return ApiResponse.success("Filtered", r);
    }
    public ApiResponse<List<Transaction>> getByProduct(Long pid) { return ApiResponse.success("OK", transactionRepository.findByProductId(pid)); }
}