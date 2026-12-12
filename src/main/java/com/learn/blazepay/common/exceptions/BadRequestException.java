package com.learn.blazepay.common.exceptions;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BadRequestException extends RuntimeException {

    private final String errorCode;
    public BadRequestException(String message, String errorCode) {
        super(message);
        this.errorCode=message;
    }
}
