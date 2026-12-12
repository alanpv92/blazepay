package com.learn.blazepay.payment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.blazepay.common.enums.OrderStatus;
import com.learn.blazepay.common.models.MoneyModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreationResponseDto {

    @JsonProperty("order_id")
    private UUID orderId;

    private MoneyModel amount;

    @JsonProperty("merchant_id")
    private UUID merchantId;

    @JsonProperty("order_status")
    private OrderStatus orderStatus;


    private Map<String,Object> notes;

    @JsonProperty("expires_at")
    private LocalDateTime expiresAt;
}
