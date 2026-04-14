package org.example.ptit_cntt2_it210_session08_ex5.custom_validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ptit_cntt2_it210_session08_ex5.model.dto.TourDto;

public class PriceValidator implements ConstraintValidator<PriceValid, TourDto> {
    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        return dto.getChildPrice() <= dto.getAdultPrice();
    }
}
