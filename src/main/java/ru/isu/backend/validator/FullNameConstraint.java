package ru.isu.backend.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = FullNameValidator.class)
@Documented
public @interface FullNameConstraint {
    String message() default "ФИО должно состоять из трёх русских слов с заглавной буквы";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}