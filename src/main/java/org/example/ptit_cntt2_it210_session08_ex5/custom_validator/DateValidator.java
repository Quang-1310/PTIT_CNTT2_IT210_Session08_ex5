package org.example.ptit_cntt2_it210_session08_ex5.custom_validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ptit_cntt2_it210_session08_ex5.model.dto.TourDto;

public class DateValidator implements ConstraintValidator<DateValid, TourDto> {
    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        return value.getEndDate() != null && value.getStartDate() != null &&
                value.getEndDate().isAfter(value.getStartDate());
    }
}
