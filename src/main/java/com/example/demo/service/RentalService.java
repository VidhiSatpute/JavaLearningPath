package com.example.demo.service;

import com.example.demo.domain.Rental;
import com.example.demo.domain.RentalStatus;
import java.util.List;

public interface RentalService {

    Rental createRental(Rental rental);

    Rental getRentalById(Long id);

    List<Rental> getAllRentals();

    List<Rental> getRentalsByCustomerId(Long customerId);

    List<Rental> getRentalsByVehicleId(Long vehicleId);

    List<Rental> getRentalsByStatus(RentalStatus status);

    Rental updateRental(Long id, Rental rental);

    void deleteRental(Long id);
}