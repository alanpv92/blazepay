package com.learn.blazepay.merchant.service;

import com.learn.blazepay.merchant.dto.ApiKeyRequestDto;
import com.learn.blazepay.merchant.dto.ApiKeyCreationResponseDto;
import com.learn.blazepay.merchant.dto.ApiKeyResponseDto;

import java.util.List;
import java.util.UUID;


public interface ApiKeyService {

    public ApiKeyCreationResponseDto createApiKey(String merchantId, ApiKeyRequestDto apiKeyRequestDto);

    public List<ApiKeyResponseDto> getApiKeysForMerchant(UUID merchantId);

    public void revokeApiKey(UUID merchantId, UUID apiKeyId);

    public ApiKeyCreationResponseDto rotateApiKey(UUID merchantId, UUID apiKeyId);
}
