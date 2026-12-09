package com.learn.blazepay.merchant.service.impl;

import com.learn.blazepay.common.exceptions.ResourceNotFoundException;
import com.learn.blazepay.common.utils.ErrorCodeMapperUtil;
import com.learn.blazepay.common.utils.SecureCodeGeneratorUtil;
import com.learn.blazepay.merchant.dto.ApiKeyRequestDto;
import com.learn.blazepay.merchant.dto.ApiKeyCreationResponseDto;
import com.learn.blazepay.merchant.dto.ApiKeyResponseDto;
import com.learn.blazepay.merchant.entity.ApiKeyEntity;
import com.learn.blazepay.merchant.repository.ApiKeyRepository;
import com.learn.blazepay.merchant.repository.MerchantRepository;
import com.learn.blazepay.merchant.service.ApiKeyService;
import com.learn.blazepay.merchant.utils.mappers.ApiKeyMapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyServiceImpl implements ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;
    private final MerchantRepository merchantRepository;
    private final ErrorCodeMapperUtil errorCodeMapperUtil;
    private final ApiKeyMapperUtil apiKeyMapperUtil;
    private final SecureCodeGeneratorUtil secureCodeGeneratorUtil;

    private ApiKeyEntity validateAndGetApiKey(UUID merchantId, UUID apiKeyId) {
        if(!merchantRepository.existsById(merchantId)){
            throw new ResourceNotFoundException(errorCodeMapperUtil.getErrorMessage("MER_NOT_FOUND"),"MER_NOT_FOUND");
        }
        return apiKeyRepository.findById(apiKeyId).orElseThrow(() -> new  ResourceNotFoundException(errorCodeMapperUtil.getErrorMessage("API_KEY_NOT_FOUND"),"API_KEY_NOT_FOUND"));
    }

    private String generateApiKeyId(){
        return  secureCodeGeneratorUtil.generate("BLAZE_",16);
    }

    private String generateApiKeySecretHash(){
        return  secureCodeGeneratorUtil.generate("BLAZE_",120);
    }

    @Override
    public ApiKeyCreationResponseDto createApiKey(String merchantId, ApiKeyRequestDto apiKeyRequestDto) {
        final var merchantEntity=merchantRepository.findById(UUID.fromString(merchantId));
        if(merchantEntity.isEmpty()){
            throw new ResourceNotFoundException(errorCodeMapperUtil.getErrorMessage("MER_NOT_FOUND"),"MER_NOT_FOUND");
        }
        final var createdApiKey=apiKeyRepository.save(apiKeyMapperUtil.fromRequestDto(apiKeyRequestDto,merchantEntity.get(),generateApiKeyId(),generateApiKeySecretHash()));
        return apiKeyMapperUtil.fromEntity(createdApiKey);

    }

    @Override
    public List<ApiKeyResponseDto> getApiKeysForMerchant(UUID merchantId) {
        return apiKeyRepository.findApiKeysForMerchant(merchantId).stream().map(apiKeyMapperUtil::fromEntityForApiKeyResponseDto).toList();
    }

    @Override
    public void revokeApiKey(UUID merchantId, UUID apiKeyId) {
        final var apiKeyToBeRevoked=validateAndGetApiKey(merchantId, apiKeyId);
        apiKeyToBeRevoked.setEnabled(false);
        apiKeyRepository.save(apiKeyToBeRevoked);
    }

    @Override
    public ApiKeyCreationResponseDto rotateApiKey(UUID merchantId, UUID apiKeyId) {
        final var apiKeyToBeRotated=validateAndGetApiKey(merchantId, apiKeyId);
        apiKeyToBeRotated.setPreviousKeySecretHash(apiKeyToBeRotated.getKeySecretHash());
        apiKeyToBeRotated.setKeySecretHash(generateApiKeySecretHash());
        apiKeyToBeRotated.setGracePeriodExpiryAt(LocalDateTime.now().plusDays(1));
        apiKeyToBeRotated.setRotatedAt(LocalDateTime.now());
        apiKeyRepository.save(apiKeyToBeRotated);
        return apiKeyMapperUtil.fromEntity(apiKeyToBeRotated);
    }


}
