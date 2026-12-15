package com.orderhub.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Represents incoming JSON request data.
public record ProductRequest(

        @NotBlank(message = "Product name is required")
        @Size(max = 255, message = "Name cannot exceed 255 characters")
        String name,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than zero")
        @Digits(integer = 17, fraction = 2)
        BigDecimal price,

        @NotNull(message = "Quantity is required")
        @PositiveOrZero(message = "Quantity cannot be negative")
        Integer quantity

) {
}