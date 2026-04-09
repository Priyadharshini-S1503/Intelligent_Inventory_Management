package com.inventra.inventra.repository;

import com.inventra.inventra.model.Transaction;
import com.inventra.inventra.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByProductId(Long productId);

    List<Transaction> findByTransactionType(TransactionType type);

    List<Transaction> findByPerformedBy(String username);

    @Query("SELECT t FROM Transaction t WHERE t.transactionDate BETWEEN :start AND :end")
    List<Transaction> findByDateRange(@Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end);
}