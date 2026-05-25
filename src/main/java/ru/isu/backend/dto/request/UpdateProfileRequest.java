package ru.isu.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import ru.isu.backend.validator.FullNameConstraint;
import java.math.BigDecimal;

@Data
public class UpdateProfileRequest {

    @FullNameConstraint
    private String fullName;

    @Email(message = "Некорректный формат Email")
    private String email;

    @Pattern(regexp = "^\\+?[78][0-9]{10}$", message = "Некорректный номер телефона")
    private String phone;

    private String bio;
    private String carBrand;
    private String carModel;
    private String carNumber;
    private String carColor;
    private BigDecimal fuelConsumption;
}