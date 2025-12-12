package com.example.demo.config;

import com.example.demo.domain.*;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.RentalRepository;
import com.example.demo.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            RentalRepository rentalRepository) {
        return args -> {
            if (customerRepository.count() == 0) {
                var c1 = new Customer(null, "Alice Example", "alice@example.com", "DL123456",
                        LocalDate.of(2026, 12, 31));
                var c2 = new Customer(null, "Bob Sample", "bob@example.com", "DL654321", LocalDate.of(2027, 6, 30));
                customerRepository.saveAll(List.of(c1, c2));
            }

            if (vehicleRepository.count() == 0) {
                var v1 = new Vehicle(null, "ABC-1234", "Toyota", "Camry", VehicleType.SEDAN, new BigDecimal("49.99"),
                        VehicleStatus.AVAILABLE);
                var v2 = new Vehicle(null, "XYZ-9876", "Honda", "CRV", VehicleType.SUV, new BigDecimal("59.99"),
                        VehicleStatus.AVAILABLE);
                vehicleRepository.saveAll(List.of(v1, v2));
            }

            if (rentalRepository.count() == 0) {
                var customers = customerRepository.findAll();
                var vehicles = vehicleRepository.findAll();

                if (!customers.isEmpty() && !vehicles.isEmpty()) {
                    var r1 = new Rental(null, vehicles.get(0).getId(), customers.get(0).getId(),
                            LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(3), new BigDecimal("149.97"),
                            RentalStatus.ACTIVE);
                    rentalRepository.saveAll(List.of(r1));
                }
            }
        };
    }
}
