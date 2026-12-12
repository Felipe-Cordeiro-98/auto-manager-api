package com.automanager.auto_manager_api.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 50)
    private String brand;

    @Column(nullable = false, length = 100)
    private String model;

    @Column(nullable = false, length = 30)
    private String color;

    @Column(name = "manufacture_year", nullable = false)
    private Integer manufactureYear;

    @Column(name = "model_year", nullable = false)
    private Integer modelYear;

    @Column(unique = true, length = 10)
    private String plate;

    @Column(name = "auction_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal auctionPrice;

    @Column(name = "auction_fee", nullable = false, precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal auctionFee = BigDecimal.ZERO;

    @Column(name = "target_sale_price", precision = 12, scale = 2)
    private BigDecimal targetSalePrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private VehicleStatus status = VehicleStatus.AUCTIONED;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}