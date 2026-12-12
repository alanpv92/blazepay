package com.learn.blazepay.common.advice;

import com.learn.blazepay.common.dto.ApiResponseDto;
import com.learn.blazepay.common.exceptions.BadRequestException;
import com.learn.blazepay.common.exceptions.DuplicateResourceException;
import com.learn.blazepay.common.exceptions.ResourceNotFoundException;
import com.learn.blazepay.common.utils.ErrorCodeMapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalErrorHandlerAdvice {

    private final ErrorCodeMapperUtil errorCodeMapperUtil;




    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponseDto> handleDuplicateResourceException(DuplicateResourceException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponseDto.error(
                ex.getMessage(),
                ex.getErrorCode()
        ));
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseDto> handleDuplicateResourceException(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponseDto.error(
                ex.getMessage(),
                ex.getErrorCode()
        ));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponseDto> handleDuplicateResourceException(BadRequestException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponseDto.error(
                ex.getMessage(),
                ex.getErrorCode()
        ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseDto> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(FieldError::getDefaultMessage)
                .orElse("Invalid request");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponseDto.error(errorMessage,"MER_INVAILD_REQUEST"));
    }
}
