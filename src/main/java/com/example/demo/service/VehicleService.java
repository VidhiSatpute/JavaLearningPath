package com.example.demo.service;

import com.example.demo.domain.Vehicle;
import com.example.demo.domain.VehicleStatus;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VehicleService {

    Vehicle createVehicle(Vehicle vehicle);

    Vehicle getVehicleById(Long id);

    List<Vehicle> getAllVehicles();

    Page<Vehicle> getAllVehicles(Pageable pageable);

    List<Vehicle> getVehiclesByStatus(VehicleStatus status);

    Vehicle updateVehicle(Long id, Vehicle vehicle);

    void deleteVehicle(Long id);

    /**
     * Update a single vehicle's status by calling a stored procedure in the DB.
     * 
     * @param id     vehicle id
     * @param status new status value (e.g. AVAILABLE, RENTED)
     */
    void updateVehicleStatus(Long id, String status);
}