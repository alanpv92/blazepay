package com.learn.blazepay.operations.entity;

import com.learn.blazepay.common.models.BaseEntityModel;
import com.learn.blazepay.common.models.MoneyModel;
import com.learn.blazepay.common.enums.SettlementStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "settlements")
public class SettlementEntity extends BaseEntityModel {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID settlementId;

    @Column(nullable = false)
    private UUID merchantId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amountInUnits",column = @Column(name = "gross_amount_units",nullable = false)),
            @AttributeOverride(name = "currency",column = @Column(name = "gross_currency",nullable = false)),
    })
    private MoneyModel grossAmount;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amountInUnits",column = @Column(name = "refund_amount_units",nullable = false)),
            @AttributeOverride(name = "currency",column = @Column(name = "refund_currency",nullable = false)),
    })
    private MoneyModel refundAmount;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amountInUnits",column = @Column(name = "gst_amount_units",nullable = false)),
            @AttributeOverride(name = "currency",column = @Column(name = "gst_currency",nullable = false)),
    })
    private MoneyModel gstAmount;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amountInUnits",column = @Column(name = "fee_amount_units",nullable = false)),
            @AttributeOverride(name = "currency",column = @Column(name = "fee_currency",nullable = false)),
    })
    private MoneyModel feeAmount;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amountInUnits",column = @Column(name = "net_amount_units",nullable = false)),
            @AttributeOverride(name = "currency",column = @Column(name = "net_currency",nullable = false)),
    })
    private MoneyModel netAmount;

    @Column(nullable = false)
    private String bankReference;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SettlementStatus status;

    private LocalDateTime processedAt;

}
