package com.learn.blazepay.merchant.utils.mappers;


import com.learn.blazepay.common.enums.MerchantStatus;
import com.learn.blazepay.merchant.dto.MerchantRequestDto;
import com.learn.blazepay.merchant.dto.MerchantResponseDto;
import com.learn.blazepay.merchant.entity.MerchantEntity;
import org.springframework.stereotype.Component;

@Component
public class MerchantMapperUtil {


    public MerchantEntity fromRequestDto(MerchantRequestDto requestDto) {
        MerchantEntity merchantEntity = new MerchantEntity();
        merchantEntity.setName(requestDto.getName());
        merchantEntity.setEmail(requestDto.getEmail());
        merchantEntity.setContactNumber(requestDto.getContactNumber());
        merchantEntity.setBusinessType(requestDto.getBusinessType());
        merchantEntity.setBusinessName(requestDto.getBusinessName());
        merchantEntity.setWebsiteUrl(requestDto.getWebsiteUrl());
        merchantEntity.setMerchantStatus(MerchantStatus.PENDING_KYC);
        merchantEntity.setGstId(requestDto.getGstId());
        merchantEntity.setPanId(requestDto.getPanId());
        merchantEntity.setSettlementBankAccount(requestDto.getSettlementBankAccount());
        merchantEntity.setSettlementBankIfsc(requestDto.getSettlementBankIfsc());
        merchantEntity.setSettlementBankAccountHolderName(requestDto.getSettlementBankHolderName());
        return merchantEntity;
    }

    public MerchantResponseDto fromEntity(MerchantEntity merchantEntity) {
        MerchantResponseDto merchantResponseDto = new MerchantResponseDto();
        merchantResponseDto.setMerchantId(merchantEntity.getMerchantId());
        merchantResponseDto.setBusinessName(merchantEntity.getBusinessName());
        merchantResponseDto.setBusinessType(merchantEntity.getBusinessType());
        merchantResponseDto.setEmail(merchantEntity.getEmail());
        merchantResponseDto.setName(merchantEntity.getName());
        merchantResponseDto.setMerchantStatus(merchantEntity.getMerchantStatus());
        return merchantResponseDto;
    }
}
