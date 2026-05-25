package ru.isu.backend.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String bio;
    private String carBrand;
    private String carModel;
    private String carNumber;
    private String carColor;
    private BigDecimal fuelConsumption;
}