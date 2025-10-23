package com.appdev.edurent.repository;

import com.appdev.edurent.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Custom query methods
    List<Transaction> findByRentalId(Long rentalId);
    List<Transaction> findByProductId(Long productId);
    List<Transaction> findByTransactionType(String transactionType);
}
