package com.learn.blazepay.payment.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.blazepay.common.enums.PaymentStatus;
import com.learn.blazepay.common.models.MoneyModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaymentResponseDto {


    @JsonProperty("payment_id")
    private UUID paymentId;


    @JsonProperty("order_id")
    private UUID orderId;

    @JsonProperty("merchant_id")
    private UUID merchantId;


    private MoneyModel money;


   @JsonProperty("payment_status")
    private PaymentStatus paymentStatus;




    @JsonProperty("bank_reference")
    private String bankReference;

    @JsonProperty("error_code")
    private String errorCode;

    @JsonProperty("error_message")
    private String errorMessage;

    @JsonProperty("authorization_date")
    private LocalDateTime authorizationDate;

    @JsonProperty("capture_at")
    private LocalDateTime capturedAt;

    @JsonProperty("failed_at")
    private LocalDateTime failedAt;

    @JsonProperty("refunded_at")
    private LocalDateTime refundedAt;


    @JsonProperty("settled_at")
    private LocalDateTime settledAt;
}
