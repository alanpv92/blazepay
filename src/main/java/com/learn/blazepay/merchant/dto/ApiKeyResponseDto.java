package com.learn.blazepay.merchant.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.blazepay.common.enums.Environment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiKeyResponseDto {

    @JsonProperty("api_key_id")
    private UUID apikeyId;

    @JsonProperty("merchant_id")
    private UUID merchantId;

    @JsonProperty("key_id")
    private String keyId;

    private Environment environment;

    @JsonProperty("is_enabled")
    private boolean enabled;
}
