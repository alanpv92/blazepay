package com.learn.blazepay.payment.repository;

import com.learn.blazepay.payment.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {

    boolean existsByMerchantIdAndReceipt(UUID merchantId, String receipt);

    Optional<OrderEntity> findByOrderIdAndMerchantId (UUID orderId, UUID merchantId);

}
