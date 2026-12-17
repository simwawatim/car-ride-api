package com.example.carbooking.fares;

import java.math.BigDecimal;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Validated
@ConfigurationProperties(prefix = "fare")
public record FareProperties(

    @NotBlank String currency,

    @Valid @NotNull Rate economy,

    @Valid @NotNull Rate premium

) {

    public record Rate(
        @NotNull BigDecimal baseFare,
        @NotNull BigDecimal perKm,
        @NotNull BigDecimal minimumFare
    ) {}

}