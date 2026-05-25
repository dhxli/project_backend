package ru.isu.backend.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class FullNameValidator implements ConstraintValidator<FullNameConstraint, String> {

    private static final Pattern FIO_PATTERN =
            Pattern.compile("^[А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false;
        return FIO_PATTERN.matcher(value.trim()).matches();
    }
}