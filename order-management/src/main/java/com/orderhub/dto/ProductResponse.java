package com.orderhub.dto;

import java.math.BigDecimal;

// Represents outgoing JSON response data.
public record ProductResponse(

        Long id,
        String name,
        BigDecimal price,
        int quantity

) {
}