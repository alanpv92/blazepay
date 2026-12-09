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
public class ApiKeyCreationResponseDto {



    @JsonProperty("merchant_id")
    private UUID merchantId;

    @JsonProperty("key_id")
    private String keyId;

    @JsonProperty("key_secret_hash")
    private String keySecretHash;

    @JsonProperty("previous_key_secret_hash")
    private String previousKeySecretHash;


    private Environment environment;

}
