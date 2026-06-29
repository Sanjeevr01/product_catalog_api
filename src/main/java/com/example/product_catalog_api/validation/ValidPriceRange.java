package com.example.product_catalog_api.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PriceRangeValidator.class)
@Target({ ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPriceRange {

    String message() default "Price is outside the allowed catalog range";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}