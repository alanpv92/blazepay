package com.learn.blazepay.payment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.blazepay.common.models.MoneyModel;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreationRequestDto {

    @NotNull(message = "amount is required")
    private MoneyModel amount;

    //order that should merchant creates
    private String receipt;

    private Map<String,Object> notes;

    @JsonProperty("expires_at")
    private LocalDateTime expiresAt;

}
