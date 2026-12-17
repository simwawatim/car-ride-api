package com.example.carbooking.fares;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class DistanceBasedFareStrategy implements FareStrategy {

    @Override
    public final BigDecimal calculate(BigDecimal distanceKm) {

        FareProperties.Rate rate = rate();

        BigDecimal fare = rate.baseFare()
                .add(rate.perKm().multiply(distanceKm));

        return fare.max(rate.minimumFare())
                .setScale(2, RoundingMode.HALF_UP);
    }

    protected abstract FareProperties.Rate rate();
}