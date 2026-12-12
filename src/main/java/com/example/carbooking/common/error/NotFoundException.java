package com.example.carbooking.common.error;

import org.springframework.http.HttpStatus;

public class NotFoundException extends ApiException {

    public NotFoundException(String what){
        super(what + "Not found");
    }
    @Override
    public  HttpStatus status (){
        return HttpStatus.NOT_FOUND;
    }
    
}
