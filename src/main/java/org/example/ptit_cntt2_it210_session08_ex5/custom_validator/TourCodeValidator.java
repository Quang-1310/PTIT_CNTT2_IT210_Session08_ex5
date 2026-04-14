package org.example.ptit_cntt2_it210_session08_ex5.custom_validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourCodeValidator implements ConstraintValidator<TourCodeValid, String> {
    private static final String REGEX = "^(VN|INT)_[0-9]{5}$";
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches(REGEX);
    }
}
