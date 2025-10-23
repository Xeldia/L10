package com.appdev.edurent.service;

import com.appdev.edurent.entity.Transaction;
import com.appdev.edurent.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    // Create
    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }
    
    // Read - Get all transactions
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
    
    // Read - Get transaction by ID
    public Optional<Transaction> getTransactionById(Long id) {
        return transactionRepository.findById(id);
    }
    
    // Read - Get transactions by rental ID
    public List<Transaction> getTransactionsByRentalId(Long rentalId) {
        return transactionRepository.findByRentalId(rentalId);
    }
    
    // Read - Get transactions by product ID
    public List<Transaction> getTransactionsByProductId(Long productId) {
        return transactionRepository.findByProductId(productId);
    }
    
    // Read - Get transactions by type
    public List<Transaction> getTransactionsByType(String transactionType) {
        return transactionRepository.findByTransactionType(transactionType);
    }
    
    // Update
    public Transaction updateTransaction(Long id, Transaction transactionDetails) {
        Optional<Transaction> optionalTransaction = transactionRepository.findById(id);
        
        if (optionalTransaction.isPresent()) {
            Transaction transaction = optionalTransaction.get();
            transaction.setRentalId(transactionDetails.getRentalId());
            transaction.setProductId(transactionDetails.getProductId());
            transaction.setTransactionType(transactionDetails.getTransactionType());
            transaction.setTransactionDate(transactionDetails.getTransactionDate());
            transaction.setTotalAmount(transactionDetails.getTotalAmount());
            return transactionRepository.save(transaction);
        }
        return null;
    }
    
    // Delete
    public boolean deleteTransaction(Long id) {
        if (transactionRepository.existsById(id)) {
            transactionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
