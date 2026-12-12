package com.learn.blazepay.operations.entity;


import com.learn.blazepay.common.models.BaseEntityModel;
import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public class SettlementPaymentId  extends BaseEntityModel {

    private UUID settlementId;
    private UUID paymentId;
}
