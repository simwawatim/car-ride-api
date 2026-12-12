package com.example.carbooking.users;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity 
@DiscriminatorValue("PASSENGER")
public class Passenger extends  User {

    protected Passenger(){

    }
    
    public Passenger(String name, String email, String passwordHash, String phone){
        super(name, email, passwordHash, phone);
    }

    @Override 
    public Role getRole(){
        return Role.PASSENGER;
    }
}
