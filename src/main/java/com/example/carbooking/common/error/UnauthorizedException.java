package com.example.carbooking.common.error;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends  ApiException{

    public UnauthorizedException(String message){
        super(message);
    }
    
    @Override 
    public HttpStatus status (){
        return  HttpStatus.UNAUTHORIZED;
    }
}
