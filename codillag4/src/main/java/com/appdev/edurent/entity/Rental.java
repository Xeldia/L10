package com.appdev.edurent.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "rental")
public class Rental {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rental_id")
    private Long rentalId;
    
    @Column(name = "product_id", nullable = false)
    private Long productId;
    
    @Column(name = "renter_id", nullable = false)
    private Long renterId;
    
    @Column(name = "renter_start_date", nullable = false)
    private LocalDate renterStartDate;
    
    @Column(name = "renter_end_date", nullable = false)
    private LocalDate renterEndDate;
    
    @Column(name = "rental_price", nullable = false)
    private Double rentalPrice;
    
    // Constructors
    public Rental() {
    }
    
    public Rental(Long productId, Long renterId, LocalDate renterStartDate, 
                 LocalDate renterEndDate, Double rentalPrice) {
        this.productId = productId;
        this.renterId = renterId;
        this.renterStartDate = renterStartDate;
        this.renterEndDate = renterEndDate;
        this.rentalPrice = rentalPrice;
    }
    
    // Getters and Setters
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
    
    public Long getRenterId() {
        return renterId;
    }
    
    public void setRenterId(Long renterId) {
        this.renterId = renterId;
    }
    
    public LocalDate getRenterStartDate() {
        return renterStartDate;
    }
    
    public void setRenterStartDate(LocalDate renterStartDate) {
        this.renterStartDate = renterStartDate;
    }
    
    public LocalDate getRenterEndDate() {
        return renterEndDate;
    }
    
    public void setRenterEndDate(LocalDate renterEndDate) {
        this.renterEndDate = renterEndDate;
    }
    
    public Double getRentalPrice() {
        return rentalPrice;
    }
    
    public void setRentalPrice(Double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }
}
