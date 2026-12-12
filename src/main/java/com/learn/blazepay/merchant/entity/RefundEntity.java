package com.learn.blazepay.merchant.entity;

import com.learn.blazepay.common.models.BaseEntityModel;
import com.learn.blazepay.common.models.MoneyModel;
import com.learn.blazepay.common.enums.RefundStatus;
import com.learn.blazepay.payment.entity.PaymentEntity;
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
@Table(name = "refunds")
public class RefundEntity  extends BaseEntityModel {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID refundId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id",nullable = false)
    private PaymentEntity payment;

    @Column(nullable = false)
    private UUID merchantId;

    @Embedded
    @Column(nullable = false)
    private MoneyModel money;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RefundStatus refundStatus;

    @Column(nullable = false)
    private String bankReference;

    private String errorCode;

    private String errorDescription;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String,Object> notes;

    @Column(nullable = false)
    private LocalDateTime processedAt;



}
