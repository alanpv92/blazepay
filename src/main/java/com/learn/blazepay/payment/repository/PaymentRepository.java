package com.learn.blazepay.payment.repository;

import com.learn.blazepay.payment.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID> {

    public List<PaymentEntity> findByOrder_orderIdAndMerchantId(UUID orderId, UUID merchantId);
}
