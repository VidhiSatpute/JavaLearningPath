package com.example.demo.service;

import com.example.demo.domain.Vehicle;
import com.example.demo.domain.VehicleStatus;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.VehicleRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import javax.sql.DataSource;
import java.util.Map;

@Service
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcCall updateVehicleStatusCall;

    public VehicleServiceImpl(VehicleRepository vehicleRepository, DataSource dataSource) {
        this.vehicleRepository = vehicleRepository;
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.updateVehicleStatusCall = new SimpleJdbcCall(this.jdbcTemplate)
                .withProcedureName("UpdateVehicleStatus")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new org.springframework.jdbc.core.SqlParameter("p_vehicle_id", java.sql.Types.NUMERIC),
                        new org.springframework.jdbc.core.SqlParameter("p_new_status", java.sql.Types.VARCHAR));
    }

    @Override
    public Vehicle createVehicle(Vehicle vehicle) {
        if (vehicleRepository.existsByRegistrationNumber(vehicle.getRegistrationNumber())) {
            throw new BadRequestException("Vehicle with registration number " +
                    vehicle.getRegistrationNumber() + " already exists");
        }
        return vehicleRepository.save(vehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Vehicle> getAllVehicles(Pageable pageable) {
        return vehicleRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getVehiclesByStatus(VehicleStatus status) {
        return vehicleRepository.findByStatus(status);
    }

    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicle) {
        Vehicle existingVehicle = getVehicleById(id);

        if (!existingVehicle.getRegistrationNumber().equals(vehicle.getRegistrationNumber()) &&
                vehicleRepository.existsByRegistrationNumber(vehicle.getRegistrationNumber())) {
            throw new BadRequestException("Vehicle with registration number " +
                    vehicle.getRegistrationNumber() + " already exists");
        }

        existingVehicle.setRegistrationNumber(vehicle.getRegistrationNumber());
        existingVehicle.setBrand(vehicle.getBrand());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setType(vehicle.getType());
        existingVehicle.setDailyRate(vehicle.getDailyRate());
        existingVehicle.setStatus(vehicle.getStatus());

        return vehicleRepository.save(existingVehicle);
    }

    @Override
    public void deleteVehicle(Long id) {
        Vehicle vehicle = getVehicleById(id);
        vehicleRepository.delete(vehicle);
    }

    @Override
    public void updateVehicleStatus(Long id, String status) {
        Map<String, Object> in = Map.of("p_vehicle_id", id, "p_new_status", status);
        updateVehicleStatusCall.execute(in);
    }
}