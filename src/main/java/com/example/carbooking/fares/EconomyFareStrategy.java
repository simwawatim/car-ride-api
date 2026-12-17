package com.example.carbooking.fares;

import org.springframework.stereotype.Component;

@Component
public class EconomyFareStrategy extends DistanceBasedFareStrategy {
    private final FareProperties properties;

    public EconomyFareStrategy(FareProperties properties) {
        this.properties = properties;
    }

    @Override
    public RideType rideType() {
        return RideType.ECONOMY;
    }

    @Override
    protected FareProperties.Rate rate() {
        return properties.economy();
    }
}