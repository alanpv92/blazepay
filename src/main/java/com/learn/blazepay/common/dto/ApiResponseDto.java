package com.learn.blazepay.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponseDto {

    private LocalDateTime timestamp;
    private Boolean isSuccess;
    private Object data;
    private String errorMessage;
    private String errorCode;


    public static ApiResponseDto success(Object data) {
        return ApiResponseDto.builder()
                .timestamp(LocalDateTime.now())
                .isSuccess(true)
                .data(data)
                .build();
    }

    public static ApiResponseDto error(String errorMessage,String errorCode) {
        return ApiResponseDto.builder()
                .timestamp(LocalDateTime.now())
                .isSuccess(false)
                .errorCode(errorCode)
                .errorMessage(errorMessage)
                .build();
    }
}
