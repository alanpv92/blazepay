package com.learn.blazepay.merchant.entity;


import com.learn.blazepay.common.models.BaseEntityModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "merchants_webhook_config")
public class MerchantWebhookConfigEntity  extends BaseEntityModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID merchantWebhookConfigId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id",nullable = false)
    private MerchantEntity merchant;


    @Column(nullable = false)
    private String targetUrl;

    @Column(nullable = false)
    private String webhookSecretHash;

    @Column(nullable = false)
    private Boolean enabled=true;


    private String eventType;





}
