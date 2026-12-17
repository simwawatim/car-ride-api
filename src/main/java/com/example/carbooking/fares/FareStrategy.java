package com.example.carbooking.fares;

import java.math.BigDecimal;

public interface FareStrategy {

    RideType rideType();
    BigDecimal calculate(BigDecimal distanceKm);
    
}
