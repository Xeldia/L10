package com.appdev.edurent.controller;

import com.appdev.edurent.entity.Rental;
import com.appdev.edurent.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {
    
    @Autowired
    private RentalService rentalService;
    
    // Create a new rental
    @PostMapping
    public ResponseEntity<Rental> createRental(@RequestBody Rental rental) {
        Rental createdRental = rentalService.createRental(rental);
        return new ResponseEntity<>(createdRental, HttpStatus.CREATED);
    }
    
    // Get all rentals
    @GetMapping
    public ResponseEntity<List<Rental>> getAllRentals() {
        List<Rental> rentals = rentalService.getAllRentals();
        return new ResponseEntity<>(rentals, HttpStatus.OK);
    }
    
    // Get rental by ID
    @GetMapping("/{id}")
    public ResponseEntity<Rental> getRentalById(@PathVariable Long id) {
        Optional<Rental> rental = rentalService.getRentalById(id);
        return rental.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // Get rentals by product ID
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Rental>> getRentalsByProductId(@PathVariable Long productId) {
        List<Rental> rentals = rentalService.getRentalsByProductId(productId);
        return new ResponseEntity<>(rentals, HttpStatus.OK);
    }
    
    // Get rentals by renter ID
    @GetMapping("/renter/{renterId}")
    public ResponseEntity<List<Rental>> getRentalsByRenterId(@PathVariable Long renterId) {
        List<Rental> rentals = rentalService.getRentalsByRenterId(renterId);
        return new ResponseEntity<>(rentals, HttpStatus.OK);
    }
    
    // Update a rental
    @PutMapping("/{id}")
    public ResponseEntity<Rental> updateRental(@PathVariable Long id, 
                                               @RequestBody Rental rentalDetails) {
        Rental updatedRental = rentalService.updateRental(id, rentalDetails);
        if (updatedRental != null) {
            return new ResponseEntity<>(updatedRental, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // Delete a rental
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRental(@PathVariable Long id) {
        boolean isDeleted = rentalService.deleteRental(id);
        if (isDeleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
