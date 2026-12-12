package com.learn.blazepay.common.utils;


import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

//TODO MOVE TO DB
@Component
public class ErrorCodeMapperUtil {

    private final Map<String, String> errorCodeMapper = Map.of(
            "MER_DUP", "Merchant with this email is already present",
            "MER_NOT_FOUND", "Merchant not found",
            "MER_INVAILD_REQUEST","invalid arguments",
            "API_KEY_NOT_FOUND","Api Key not found",
            "ORDER_DUPLICATE_RECEPIT","Receipts should be unique",
            "ORDER_NOT_FOUND","Order not found ",
            "ORDER_INVAILD_CANCEL","Cannot cancel order that has been already cancelled or Paid"
    );

    public String getErrorMessage(String errorCode) {
        return errorCodeMapper.getOrDefault(
                errorCode,
                "Unknown error occurred"
        );
    }
}