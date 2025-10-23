package com.appdev.edurent.repository;

import com.appdev.edurent.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {
    // Custom query methods
    List<Rental> findByProductId(Long productId);
    List<Rental> findByRenterId(Long renterId);
}
