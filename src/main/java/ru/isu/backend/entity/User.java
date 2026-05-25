package ru.isu.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "email", nullable = true)  // ← ИЗМЕНИТЕ nullable = true
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "phone", nullable = true)  // ← ИЗМЕНИТЕ nullable = true
    private String phone;

    private String bio;
    private String role;

    @Column(name = "car_brand")
    private String carBrand;

    @Column(name = "car_model")
    private String carModel;

    @Column(name = "car_number")
    private String carNumber;

    @Column(name = "car_color")
    private String carColor;

    @Column(name = "fuel_consumption")
    private BigDecimal fuelConsumption;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}