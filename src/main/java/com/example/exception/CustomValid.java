package com.example.exception;
import com.example.exception.StartwithIndia;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotEmpty;

import java.lang.annotation.*;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.ElementType.CONSTRUCTOR;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;


@Documented
@Constraint(validatedBy = {StartwithIndia.class})
@Target({FIELD})
@Retention(RUNTIME)
public @interface CustomValid {

    String message() default "{Username must start with IND}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

