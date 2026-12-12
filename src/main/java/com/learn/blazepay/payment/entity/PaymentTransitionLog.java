package com.learn.blazepay.payment.entity;

import com.learn.blazepay.common.enums.PaymentActor;
import com.learn.blazepay.common.enums.PaymentEvent;
import com.learn.blazepay.common.enums.PaymentStatus;
import com.learn.blazepay.common.models.BaseEntityModel;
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
@Table(name = "payment_transition_log")
public class PaymentTransitionLog extends BaseEntityModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID paymentTransitionLogId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id",nullable = false)
    private PaymentEntity payment;

    @Enumerated(EnumType.STRING)
    @Column(name ="from_status")
    private PaymentStatus  fromStatus;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentEvent event;

    @Enumerated(EnumType.STRING)
    @Column(name ="to_status")
    private PaymentStatus  toStatus;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentActor actor;

    @Column(nullable = false)
    private LocalDateTime occurredAt;


}
