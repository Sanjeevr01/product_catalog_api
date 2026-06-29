package com.example.product_catalog_api.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigDecimal;

public class PriceRangeValidator implements ConstraintValidator<ValidPriceRange, BigDecimal> {

    private static final BigDecimal MIN_PRICE = new BigDecimal("1.00");
    private static final BigDecimal MAX_PRICE = new BigDecimal("10000.00");

    @Override
    public void initialize(ValidPriceRange constraintAnnotation) {
        // Initialization logic if needed
    }

    @Override
    public boolean isValid(BigDecimal value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // Let @NotNull handle null checking if applied
        }

        // Returns true only if price is between MIN_PRICE and MAX_PRICE inclusive
        return value.compareTo(MIN_PRICE) >= 0 && value.compareTo(MAX_PRICE) <= 0;
    }
}