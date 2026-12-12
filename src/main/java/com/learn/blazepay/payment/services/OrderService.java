package com.learn.blazepay.payment.services;

import com.learn.blazepay.payment.dto.OrderCreationRequestDto;
import com.learn.blazepay.payment.dto.OrderCreationResponseDto;
import com.learn.blazepay.payment.dto.PaymentResponseDto;

import java.util.List;
import java.util.UUID;

public interface OrderService {

    public OrderCreationResponseDto createOrder(UUID merchantId, OrderCreationRequestDto orderCreationRequestDto);

    public OrderCreationResponseDto getOrderById(UUID merchantId,UUID orderId);

    public OrderCreationResponseDto cancelOrder(UUID merchantId,UUID orderId);

    public List<PaymentResponseDto> getPayments(UUID merchantId,UUID orderId);


}
