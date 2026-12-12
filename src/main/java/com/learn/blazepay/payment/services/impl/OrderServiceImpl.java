package com.learn.blazepay.payment.services.impl;

import com.learn.blazepay.common.enums.OrderStatus;
import com.learn.blazepay.common.exceptions.BadRequestException;
import com.learn.blazepay.common.exceptions.DuplicateResourceException;
import com.learn.blazepay.common.exceptions.ResourceNotFoundException;
import com.learn.blazepay.common.utils.ErrorCodeMapperUtil;
import com.learn.blazepay.payment.dto.OrderCreationRequestDto;
import com.learn.blazepay.payment.dto.OrderCreationResponseDto;
import com.learn.blazepay.payment.dto.PaymentResponseDto;
import com.learn.blazepay.payment.entity.OrderEntity;
import com.learn.blazepay.payment.repository.OrderRepository;
import com.learn.blazepay.payment.repository.PaymentRepository;
import com.learn.blazepay.payment.services.OrderService;
import com.learn.blazepay.payment.utils.mapper.OrderMapperUtil;
import com.learn.blazepay.payment.utils.mapper.PaymentMapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapperUtil orderMapperUtil;
    private final ErrorCodeMapperUtil errorCodeMapperUtil;
    private final PaymentMapperUtil paymentMapperUtil;
    private final PaymentRepository paymentRepository;

    private OrderEntity validateAndReturnOrder(UUID merchantId,UUID orderId) {
        return orderRepository.findByOrderIdAndMerchantId(orderId,merchantId).orElseThrow(
                () -> new ResourceNotFoundException(errorCodeMapperUtil.getErrorMessage("ORDER_NOT_FOUND"),"ORDER_NOT_FOUND")
        );
    }


    @Override
    public OrderCreationResponseDto createOrder(UUID merchantId, OrderCreationRequestDto orderCreationRequestDto) {
      if(orderCreationRequestDto.getReceipt()!=null &&  orderRepository.existsByMerchantIdAndReceipt(merchantId, orderCreationRequestDto.getReceipt())){
          throw new DuplicateResourceException(errorCodeMapperUtil.getErrorMessage("ORDER_DUPLICATE_RECEPIT"),"ORDER_DUPLICATE_RECEPIT");
      }
      final var orderCreated=orderRepository.save(orderMapperUtil.fromOrderCreationRequestDto(merchantId,orderCreationRequestDto));
      return orderMapperUtil.fromOrderEntity(orderCreated);

    }

    @Override
    public OrderCreationResponseDto getOrderById(UUID merchantId, UUID orderId) {
        return orderMapperUtil.fromOrderEntity(validateAndReturnOrder(merchantId,orderId));
    }

    @Override
    public OrderCreationResponseDto cancelOrder(UUID merchantId, UUID orderId) {
        final var orderToBeCancelled=validateAndReturnOrder(merchantId,orderId);
        if(orderToBeCancelled.getOrderStatus()== OrderStatus.CANCELED|| orderToBeCancelled.getOrderStatus()==OrderStatus.PAID){
            throw  new BadRequestException(errorCodeMapperUtil.getErrorMessage("ORDER_INVAILD_CANCEL"),"ORDER_INVAILD_CANCEL");
        }
        orderToBeCancelled.setOrderStatus(OrderStatus.CANCELED);
        orderRepository.save(orderToBeCancelled);
        return orderMapperUtil.fromOrderEntity(orderToBeCancelled);
    }

    @Override
    public List<PaymentResponseDto> getPayments(UUID merchantId, UUID orderId) {
       validateAndReturnOrder( merchantId,orderId);
       return paymentRepository.findByOrder_orderIdAndMerchantId(orderId,merchantId).stream().map(paymentMapperUtil::fromEntity).toList();
    }


}
