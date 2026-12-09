package com.learn.blazepay.common.exceptions;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException {
    private final String errorCode;
    public ResourceNotFoundException(String message,String errorCode) {
        super(message);
        this.errorCode =errorCode;
    }
}
