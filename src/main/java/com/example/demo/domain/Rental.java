package com.example.demo.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "rentals")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rental {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Vehicle ID is required")
    @Column(nullable = false)
    private Long vehicleId;
    
    @NotNull(message = "Customer ID is required")
    @Column(nullable = false)
    private Long customerId;
    
    @NotNull(message = "Start date is required")
    @Column(nullable = false)
    private LocalDateTime startDate;
    
    @Column
    private LocalDateTime endDate;
    
    @NotNull(message = "Total cost is required")
    @DecimalMin(value = "0.01", message = "Total cost must be greater than zero")
    @Column(nullable = false)
    private BigDecimal totalCost;
    
    @NotNull(message = "Rental status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RentalStatus status;
}
