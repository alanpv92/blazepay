package com.learn.blazepay.payment.utils.mapper;


import com.learn.blazepay.payment.dto.PaymentResponseDto;
import com.learn.blazepay.payment.entity.PaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapperUtil {

    public PaymentResponseDto fromEntity(PaymentEntity paymentEntity) {
        PaymentResponseDto paymentResponseDto = new PaymentResponseDto();
        paymentResponseDto.setPaymentId(paymentEntity.getPaymentId());
        paymentResponseDto.setPaymentStatus(paymentEntity.getPaymentStatus());
        paymentResponseDto.setBankReference(paymentEntity.getBankReference());
        paymentResponseDto.setErrorCode(paymentEntity.getErrorCode());
        paymentResponseDto.setErrorMessage(paymentEntity.getErrorMessage());
        paymentResponseDto.setAuthorizationDate(paymentEntity.getAuthorizationDate());
        paymentResponseDto.setCapturedAt(paymentEntity.getCapturedAt());
        paymentResponseDto.setMoney(paymentEntity.getMoney());
       return paymentResponseDto;
    }
}
