package com.learn.blazepay.operations.entity;

import com.learn.blazepay.common.models.BaseEntityModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "settlements_payments")
public class SettlementPaymentEntity{

    @EmbeddedId
    private SettlementPaymentId settlementPaymentId;

}
