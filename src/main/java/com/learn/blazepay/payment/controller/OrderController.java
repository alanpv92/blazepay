package com.learn.blazepay.payment.controller;

import com.learn.blazepay.payment.dto.OrderCreationRequestDto;
import com.learn.blazepay.payment.dto.OrderCreationResponseDto;
import com.learn.blazepay.payment.dto.PaymentResponseDto;

import com.learn.blazepay.payment.services.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{merchantId}")
    public ResponseEntity<OrderCreationResponseDto> createOrder(@PathVariable UUID merchantId, @RequestBody @Valid OrderCreationRequestDto orderCreationRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(merchantId, orderCreationRequestDto));
    }

    @GetMapping("/{merchantId}/{orderId}")
    public ResponseEntity<OrderCreationResponseDto> getOrder(@PathVariable UUID merchantId, @PathVariable UUID orderId) {
        return ResponseEntity.ok(orderService.getOrderById(merchantId, orderId));
    }

    @PostMapping("cancel/{merchantId}/{orderId}")
    public ResponseEntity<OrderCreationResponseDto> cancelOrder(@PathVariable UUID merchantId, @PathVariable UUID orderId) {
        return ResponseEntity.ok(orderService.cancelOrder(merchantId, orderId));
    }

    @GetMapping("payments/{merchantId}/{orderId}")
    public ResponseEntity<List<PaymentResponseDto>> getPayments(@PathVariable UUID merchantId, @PathVariable UUID orderId) {
        return ResponseEntity.ok(orderService.getPayments(merchantId,orderId));
    }
}


//get order by id
//to cancel order  //cannot cancel if order is cannceld or paid
//list payment for a order (merchant id and order id)