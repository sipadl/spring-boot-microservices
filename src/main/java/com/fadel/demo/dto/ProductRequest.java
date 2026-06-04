package com.fadel.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductRequest(
    @NotBlank(message = "Name is required")
    String name,

    @NotBlank(message = "SKU is required")
    String sku,

    String description,

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be > 0")
    BigDecimal price,

    @NotNull(message = "Stock is required")
    @DecimalMin(value = "0", message = "Stock cannot be negative")
    Integer stock
) {}
