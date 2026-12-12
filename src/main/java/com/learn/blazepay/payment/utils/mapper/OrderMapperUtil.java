package com.learn.blazepay.payment.utils.mapper;

import com.learn.blazepay.common.enums.OrderStatus;
import com.learn.blazepay.payment.dto.OrderCreationRequestDto;
import com.learn.blazepay.payment.dto.OrderCreationResponseDto;
import com.learn.blazepay.payment.entity.OrderEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class OrderMapperUtil {

    public OrderEntity fromOrderCreationRequestDto(UUID merchantId, OrderCreationRequestDto orderCreationRequestDto) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setMoney(orderCreationRequestDto.getAmount());
        orderEntity.setMerchantId(merchantId);
        orderEntity.setOrderStatus(OrderStatus.CREATED);
        orderEntity.setExpiresAt(orderCreationRequestDto.getExpiresAt());
        orderEntity.setNotes(orderCreationRequestDto.getNotes());
        orderEntity.setAttempts(0);
        orderEntity.setReceipt(orderCreationRequestDto.getReceipt());
        return orderEntity;
    }

    public OrderCreationResponseDto fromOrderEntity(OrderEntity orderEntity) {
        OrderCreationResponseDto orderCreationResponseDto = new OrderCreationResponseDto();
        orderCreationResponseDto.setOrderId(orderEntity.getOrderId());
        orderCreationResponseDto.setAmount(orderEntity.getMoney());
        orderCreationResponseDto.setMerchantId(orderEntity.getMerchantId());
        orderCreationResponseDto.setOrderStatus(orderEntity.getOrderStatus());
        orderCreationResponseDto.setExpiresAt(orderEntity.getExpiresAt());
        orderCreationResponseDto.setNotes(orderEntity.getNotes());
        return orderCreationResponseDto;
    }
}
