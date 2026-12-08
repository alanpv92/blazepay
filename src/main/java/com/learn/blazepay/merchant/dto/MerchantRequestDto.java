package com.learn.blazepay.merchant.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.blazepay.common.enums.BusinessType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MerchantRequestDto {

    @NotBlank(message = "name should not be empty")
    private String name;

    @Email(message = "email is invalid")
    private String email;

    @JsonProperty("contact_number")
    @NotBlank(message = "contact number should not be empty")
    private String contactNumber;

    @NotBlank(message = "password should not be empty")
    private String password;

    @NotBlank(message = "business name should not be empty")
    @JsonProperty("business_name")
    private String businessName;

    @JsonProperty("website_url")
    private String websiteUrl;

    @JsonProperty("business_type")
    private BusinessType businessType;

    @NotBlank(message = "gst id should not be empty")
    @JsonProperty("gst_id")
    private String gstId;

    @NotBlank(message = "pan id should not be empty")
    @JsonProperty("pan_id")
    private String panId;

    @NotBlank(message = "settlement bank account should not be empty")
    @JsonProperty("settlement_bank_account")
    private String settlementBankAccount;

    @NotBlank(message = "settlement bank ifsc should not be empty")
    @JsonProperty("settlement_bank_ifsc")
    private String settlementBankIfsc;

    @NotBlank(message = "settlement bank holder name should not be empty")
    @JsonProperty("settlement_bank_holder_name")
    private String settlementBankHolderName;
}
