package com.example.carbooking.drivers;

import com.example.carbooking.common.LocationRequest;
import com.example.carbooking.security.AuthenticatedUser;
import com.example.carbooking.users.UserResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/drivers/me")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/online")
    public UserResponse goOnline(@AuthenticationPrincipal AuthenticatedUser user,
                                 @Valid @RequestBody LocationRequest location) {
        return driverService.goOnline(user.id(), location.toLocation());
    }

    @PostMapping("/offline")
    public UserResponse goOffline(@AuthenticationPrincipal AuthenticatedUser user) {
        return driverService.goOffline(user.id());
    }
}