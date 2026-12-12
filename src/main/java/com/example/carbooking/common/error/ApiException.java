package com.example.carbooking.common.error;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;

public abstract class ApiException extends RuntimeException{

    protected ApiException (String message) {
        super(message);
    }

    public  abstract HttpStatus status();
    public Map<String, Object> body () {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", getMessage());
        return  body;

    };

    
}


