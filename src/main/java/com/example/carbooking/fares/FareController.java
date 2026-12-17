package com.example.carbooking.fares;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/fares")
public class FareController {
    private final FareService fareService;

    public FareController(FareService fareService) {
        this.fareService = fareService;
    }

    @PostMapping("/estimate")
    public FareQuote estimate(@Valid @RequestBody TripRequest request) {
        return fareService.quote(request.rideType(),
                request.pickup().toLocation(), request.dropoff().toLocation());
    }
}