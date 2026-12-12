package com.learn.blazepay.merchant.entity;

import com.learn.blazepay.common.enums.BusinessType;
import com.learn.blazepay.common.enums.MerchantStatus;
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
@Table(name = "merchants")
public class MerchantEntity extends BaseEntityModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID merchantId;

    @Column(nullable = false,length = 200)
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String contactNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BusinessType businessType;

    @Column(nullable = false)
    private String businessName;

    private String websiteUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MerchantStatus merchantStatus;

    @Column(nullable = false)
    private String gstId;

    @Column(nullable = false)
    private String panId;

    @Column(nullable = false)
    private String settlementBankAccount;

    @Column(nullable = false)
    private String settlementBankIfsc;

    @Column(nullable = false)
    private String settlementBankAccountHolderName;



}
