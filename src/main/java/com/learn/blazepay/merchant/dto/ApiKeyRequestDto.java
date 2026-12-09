package com.learn.blazepay.merchant.dto;

import com.learn.blazepay.common.enums.Environment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiKeyRequestDto {

    @NotNull(message = "environment is required")
    private Environment environment;
}
