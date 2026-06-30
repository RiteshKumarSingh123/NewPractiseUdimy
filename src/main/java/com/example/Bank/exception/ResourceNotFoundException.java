package com.example.Bank.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String resourceName,String fieldName, String fieldValue){
        super(String.format("%s -> user not found for the given %s and '%s' ",resourceName,fieldName,fieldValue));
    }
}
