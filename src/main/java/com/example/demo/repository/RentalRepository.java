package com.example.demo.repository;

import com.example.demo.domain.Rental;
import com.example.demo.domain.RentalStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomerId(Long customerId);

    List<Rental> findByVehicleId(Long vehicleId);

    List<Rental> findByStatus(RentalStatus status);
}