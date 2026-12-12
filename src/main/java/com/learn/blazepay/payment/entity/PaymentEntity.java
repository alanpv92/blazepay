package com.learn.blazepay.payment.entity;


import com.learn.blazepay.common.models.BaseEntityModel;
import com.learn.blazepay.common.models.MoneyModel;
import com.learn.blazepay.common.enums.PaymentMethods;
import com.learn.blazepay.common.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "payments")
public class PaymentEntity extends BaseEntityModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID paymentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private OrderEntity order;

    @Column(nullable = false)
    private UUID merchantId;

    @Embedded
    private MoneyModel money;

    @Column(nullable = false)
    private String idempotencyKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethods paymentMethods;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String,Object> methodDetails;

    @Column(nullable = false)
    private String bankReference;

    private String errorCode;

    private String errorMessage;

    private LocalDateTime authorizationDate;

    private LocalDateTime capturedAt;

    private LocalDateTime failedAt;


    private LocalDateTime refundedAt;

    private LocalDateTime settledAt;


}
