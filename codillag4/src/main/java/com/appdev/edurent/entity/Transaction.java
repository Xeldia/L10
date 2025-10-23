package com.appdev.edurent.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "transaction")
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;
    
    @Column(name = "rental_id", nullable = false)
    private Long rentalId;
    
    @Column(name = "product_id", nullable = false)
    private Long productId;
    
    @Column(name = "transaction_type", nullable = false, length = 50)
    private String transactionType;
    
    @Column(name = "transaction_date", nullable = false)
    private LocalDate transactionDate;
    
    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;
    
    // Constructors
    public Transaction() {
    }
    
    public Transaction(Long rentalId, Long productId, String transactionType, 
                      LocalDate transactionDate, Double totalAmount) {
        this.rentalId = rentalId;
        this.productId = productId;
        this.transactionType = transactionType;
        this.transactionDate = transactionDate;
        this.totalAmount = totalAmount;
    }
    
    // Getters and Setters
    public Long getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }
    
    public Long getRentalId() {
        return rentalId;
    }
    
    public void setRentalId(Long rentalId) {
        this.rentalId = rentalId;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
    
    public LocalDate getTransactionDate() {
        return transactionDate;
    }
    
    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }
    
    public Double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
