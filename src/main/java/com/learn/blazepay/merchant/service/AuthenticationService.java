package com.learn.blazepay.merchant.service;


import com.learn.blazepay.merchant.dto.MerchantRequestDto;
import com.learn.blazepay.merchant.dto.MerchantResponseDto;

public interface AuthenticationService {

    public MerchantResponseDto registerMerchant(MerchantRequestDto merchantRequestDto);
}
