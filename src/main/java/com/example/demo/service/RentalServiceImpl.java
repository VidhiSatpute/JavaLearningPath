package com.example.demo.service;

import com.example.demo.domain.Rental;
import com.example.demo.domain.RentalStatus;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.RentalRepository;
import com.example.demo.repository.VehicleRepository;
import com.example.demo.repository.CustomerRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RentalServiceImpl implements RentalService {

    private final RentalRepository rentalRepository;
    private final VehicleRepository vehicleRepository;
    private final CustomerRepository customerRepository;

    public RentalServiceImpl(RentalRepository rentalRepository,
            VehicleRepository vehicleRepository,
            CustomerRepository customerRepository) {
        this.rentalRepository = rentalRepository;
        this.vehicleRepository = vehicleRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public Rental createRental(Rental rental) {
        // Validate that the vehicle exists
        if (!vehicleRepository.existsById(rental.getVehicleId())) {
            throw new BadRequestException("Vehicle with id " + rental.getVehicleId() + " does not exist");
        }

        // Validate that the customer exists
        if (!customerRepository.existsById(rental.getCustomerId())) {
            throw new BadRequestException("Customer with id " + rental.getCustomerId() + " does not exist");
        }

        return rentalRepository.save(rental);
    }

    @Override
    @Transactional(readOnly = true)
    public Rental getRentalById(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rental> getRentalsByCustomerId(Long customerId) {
        return rentalRepository.findByCustomerId(customerId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rental> getRentalsByVehicleId(Long vehicleId) {
        return rentalRepository.findByVehicleId(vehicleId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rental> getRentalsByStatus(RentalStatus status) {
        return rentalRepository.findByStatus(status);
    }

    @Override
    public Rental updateRental(Long id, Rental rental) {
        Rental existingRental = getRentalById(id);

        // Validate that the vehicle exists
        if (!vehicleRepository.existsById(rental.getVehicleId())) {
            throw new BadRequestException("Vehicle with id " + rental.getVehicleId() + " does not exist");
        }

        // Validate that the customer exists
        if (!customerRepository.existsById(rental.getCustomerId())) {
            throw new BadRequestException("Customer with id " + rental.getCustomerId() + " does not exist");
        }

        existingRental.setVehicleId(rental.getVehicleId());
        existingRental.setCustomerId(rental.getCustomerId());
        existingRental.setStartDate(rental.getStartDate());
        existingRental.setEndDate(rental.getEndDate());
        existingRental.setTotalCost(rental.getTotalCost());
        existingRental.setStatus(rental.getStatus());

        return rentalRepository.save(existingRental);
    }

    @Override
    public void deleteRental(Long id) {
        Rental rental = getRentalById(id);
        rentalRepository.delete(rental);
    }
}
