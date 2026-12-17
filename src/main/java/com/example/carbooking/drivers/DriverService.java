package com.example.carbooking.drivers;

import org.springframework.stereotype.Service;

import com.example.carbooking.common.Location;
import com.example.carbooking.common.error.ForbiddenException;
import com.example.carbooking.common.error.NotFoundException;
import com.example.carbooking.users.Driver;
import com.example.carbooking.users.User;
import com.example.carbooking.users.UserRepository;
import com.example.carbooking.users.UserResponse;

import jakarta.transaction.Transactional;

@Service
public class DriverService {

    private final UserRepository users;

    public  DriverService(UserRepository users){
        this.users = users;
    }

    public Driver load(Long UserId){
        User user = users.findById(UserId).orElseThrow(
            () -> new NotFoundException("user"));

        if (user instanceof Driver driver){
            return  driver;
        }
        throw new ForbiddenException("only drivers can do this");
        
    }

    @Transactional
    public UserResponse goOnline(Long driverId, Location location){
        Driver driver = load(driverId);
        driver.goOffline();
        return UserResponse.from(driver);


    }
    
    @Transactional
    public  UserResponse goOffline(Long driverId){
        Driver driver = load(driverId);
        driver.goOffline();
        return  UserResponse.from(driver);
    }
}
