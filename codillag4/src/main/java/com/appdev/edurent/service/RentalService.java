package com.appdev.edurent.service;

import com.appdev.edurent.entity.Rental;
import com.appdev.edurent.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RentalService {
    
    @Autowired
    private RentalRepository rentalRepository;
    
    // Create
    public Rental createRental(Rental rental) {
        return rentalRepository.save(rental);
    }
    
    // Read - Get all rentals
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }
    
    // Read - Get rental by ID
    public Optional<Rental> getRentalById(Long id) {
        return rentalRepository.findById(id);
    }
    
    // Read - Get rentals by product ID
    public List<Rental> getRentalsByProductId(Long productId) {
        return rentalRepository.findByProductId(productId);
    }
    
    // Read - Get rentals by renter ID
    public List<Rental> getRentalsByRenterId(Long renterId) {
        return rentalRepository.findByRenterId(renterId);
    }
    
    // Update
    public Rental updateRental(Long id, Rental rentalDetails) {
        Optional<Rental> optionalRental = rentalRepository.findById(id);
        
        if (optionalRental.isPresent()) {
            Rental rental = optionalRental.get();
            rental.setProductId(rentalDetails.getProductId());
            rental.setRenterId(rentalDetails.getRenterId());
            rental.setRenterStartDate(rentalDetails.getRenterStartDate());
            rental.setRenterEndDate(rentalDetails.getRenterEndDate());
            rental.setRentalPrice(rentalDetails.getRentalPrice());
            return rentalRepository.save(rental);
        }
        return null;
    }
    
    // Delete
    public boolean deleteRental(Long id) {
        if (rentalRepository.existsById(id)) {
            rentalRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
