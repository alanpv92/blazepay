package com.learn.blazepay.merchant.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.blazepay.common.enums.BusinessType;
import com.learn.blazepay.common.enums.MerchantStatus;
import lombok.Data;

import java.util.UUID;

@Data
public class MerchantResponseDto {


    @JsonProperty("merchant_id")
    private UUID merchantId;
    private String name;
    private String email;
    @JsonProperty("business_name")
    private String businessName;
    @JsonProperty("business_type")
    private BusinessType businessType;
    @JsonProperty("merchant_status")
    private MerchantStatus merchantStatus;



}
