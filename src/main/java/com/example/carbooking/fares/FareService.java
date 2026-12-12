package com.example.carbooking.fares;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.carbooking.common.Location;
import com.example.carbooking.common.distance.DistanceCalculator;
import com.example.carbooking.common.error.ValidationException;

@Service
public class FareService {

    private final Map<RideType, FareStrategy> strategies =
            new EnumMap<>(RideType.class);

    private final DistanceCalculator distanceCalculator;
    private final String currency;

    public FareService(
            List<FareStrategy> strategyList,
            DistanceCalculator distanceCalculator,
            FareProperties properties) {

        for (FareStrategy strategy : strategyList) {
            strategies.put(strategy.rideType(), strategy);
        }

        for (RideType type : RideType.values()) {
            if (!strategies.containsKey(type)) {
                throw new IllegalStateException(
                        "No fare strategy for " + type
                );
            }
        }

        this.distanceCalculator = distanceCalculator;
        this.currency = properties.currency();
    }

    public FareQuote quote(RideType rideType, BigDecimal distanceKm) {

        BigDecimal fare = strategies.get(rideType).calculate(distanceKm);

        return new FareQuote(rideType, distanceKm, fare, currency);
    }

    public FareQuote quote(
            RideType rideType,
            Location pickup,
            Location dropoff) {

        if (pickup.equals(dropoff)) {
            throw new ValidationException(
                    "dropoff",
                    "must be different from pickup"
            );
        }

        return quote(
                rideType,
                distanceCalculator.distanceKm(pickup, dropoff)
        );
    }
}
