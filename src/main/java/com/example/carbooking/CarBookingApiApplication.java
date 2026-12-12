package com.example.carbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CarBookingApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarBookingApiApplication.class, args);
	}

}
