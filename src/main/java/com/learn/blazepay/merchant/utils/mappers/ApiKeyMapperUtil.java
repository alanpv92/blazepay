package com.learn.blazepay.merchant.utils.mappers;

import com.learn.blazepay.common.utils.SecureCodeGeneratorUtil;
import com.learn.blazepay.merchant.dto.ApiKeyRequestDto;
import com.learn.blazepay.merchant.dto.ApiKeyCreationResponseDto;
import com.learn.blazepay.merchant.dto.ApiKeyResponseDto;
import com.learn.blazepay.merchant.entity.ApiKeyEntity;
import com.learn.blazepay.merchant.entity.MerchantEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ApiKeyMapperUtil {


    public ApiKeyEntity fromRequestDto( ApiKeyRequestDto apiKeyRequestDto,MerchantEntity merchant,String keyId,String keySecretHash) {
        ApiKeyEntity apiKeyEntity = new ApiKeyEntity();
        //TODO MOVE PREFIX TO A COMMON FOLDER
        apiKeyEntity.setKeyId(keyId);
        //TODO NEED TO DO ENCRYPTION
        apiKeyEntity.setKeySecretHash(keySecretHash);
        apiKeyEntity.setEnabled(true);
        apiKeyEntity.setEnvironment(apiKeyRequestDto.getEnvironment());
        apiKeyEntity.setMerchant(merchant);
        return apiKeyEntity;
    }



    public ApiKeyCreationResponseDto fromEntity(ApiKeyEntity apiKeyEntity) {
        ApiKeyCreationResponseDto apiKeyResponseDto = new ApiKeyCreationResponseDto();
        apiKeyResponseDto.setEnvironment(apiKeyEntity.getEnvironment());
        apiKeyResponseDto.setKeySecretHash(apiKeyEntity.getKeySecretHash());
        apiKeyResponseDto.setPreviousKeySecretHash(apiKeyEntity.getPreviousKeySecretHash());
        apiKeyResponseDto.setKeyId(apiKeyEntity.getKeyId());
        apiKeyResponseDto.setMerchantId(apiKeyEntity.getMerchant().getMerchantId());
        apiKeyResponseDto.setEnvironment(apiKeyEntity.getEnvironment());
        return apiKeyResponseDto;
    }

        public ApiKeyResponseDto fromEntityForApiKeyResponseDto(ApiKeyEntity apiKeyEntity ) {
          ApiKeyResponseDto apiKeyResponseDto = new ApiKeyResponseDto();
          apiKeyResponseDto.setApikeyId(apiKeyEntity.getId());
          apiKeyResponseDto.setEnvironment(apiKeyEntity.getEnvironment());
          apiKeyResponseDto.setKeyId(apiKeyEntity.getKeyId());
          apiKeyResponseDto.setMerchantId(apiKeyEntity.getMerchant().getMerchantId());
          apiKeyResponseDto.setEnabled(apiKeyEntity.isEnabled());
          return apiKeyResponseDto;
        }

}
