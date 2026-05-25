package ru.isu.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import ru.isu.backend.validator.FullNameConstraint;

@Data
public class RegisterRequest {

    @FullNameConstraint
    private String fullName;

    @Email(message = "Некорректный формат Email")
    private String email;

    @Pattern(regexp = "^\\+?[78][0-9]{10}$", message = "Некорректный номер телефона")
    private String phone;

    @Size(min = 6, message = "Пароль должен содержать минимум 6 символов")
    private String password;
}