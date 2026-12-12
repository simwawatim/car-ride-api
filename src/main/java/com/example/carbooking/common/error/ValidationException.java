package com.example.carbooking.common.error;

import java.util.Map;

import org.springframework.http.HttpStatus;

public class ValidationException extends ApiException {

    private final Map<String, String> fields;
    public ValidationException(Map<String, String> fields) {
        super("validation failed");
        this.fields = Map.copyOf(fields);
    }
    public ValidationException(String field, String message) {
        this(Map.of(field, message));
    }
        
    @Override 
    public HttpStatus status() {
        return  HttpStatus.UNPROCESSABLE_CONTENT;
    }

    @Override 
    public Map<String, Object> body() {
        Map<String, Object> body = super.body();
        body.put("fields", fields);
        return body;
    }
}
