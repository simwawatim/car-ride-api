package com.example.carbooking.fares;


import org.springframework.stereotype.Component;

@Component
public class PremiumFareStrategy extends DistanceBasedFareStrategy {

    private final FareProperties properties;

    public PremiumFareStrategy(FareProperties properties) {
        this.properties = properties;
    }

    @Override
    public RideType rideType() {
        return RideType.PREMIUM;
    }

    @Override
    protected FareProperties.Rate rate() {
        return properties.premium();
    }
}
