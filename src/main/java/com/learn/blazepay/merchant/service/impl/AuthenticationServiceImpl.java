package com.learn.blazepay.merchant.service.impl;

import com.learn.blazepay.common.exceptions.DuplicateResourceException;
import com.learn.blazepay.common.utils.ErrorCodeMapperUtil;
import com.learn.blazepay.common.utils.PasswordHashingUtil;
import com.learn.blazepay.merchant.dto.MerchantRequestDto;
import com.learn.blazepay.merchant.dto.MerchantResponseDto;
import com.learn.blazepay.merchant.repository.AppUserRepository;
import com.learn.blazepay.merchant.repository.MerchantRepository;
import com.learn.blazepay.merchant.service.AuthenticationService;
import com.learn.blazepay.merchant.utils.mappers.AppUserMapperUtil;
import com.learn.blazepay.merchant.utils.mappers.MerchantMapperUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final MerchantRepository merchantRepository;
    private final AppUserRepository appUserRepository;
    private final ErrorCodeMapperUtil errorCodeMapperUtil;
    private final MerchantMapperUtil merchantMapperUtil;
    private final AppUserMapperUtil appUserMapperUtil;
    private final PasswordHashingUtil passwordHashingUtil;


    @Transactional
    @Override
    public MerchantResponseDto registerMerchant(MerchantRequestDto merchantRequestDto) {

        if(merchantRepository.findByEmail(merchantRequestDto.getEmail()).isPresent()) {
            throw new DuplicateResourceException(
                    errorCodeMapperUtil.getErrorMessage("MER_DUP"),
                    "MER_DUP"
            );
        }

        final var merchantEntityToBeSaved=merchantMapperUtil.fromRequestDto(merchantRequestDto);

        final var createdMerchantEntity= merchantRepository.save(merchantEntityToBeSaved);

        appUserRepository.save(appUserMapperUtil.getAppUserEntity(createdMerchantEntity,passwordHashingUtil.hashPassword(merchantRequestDto.getPassword())));

        return merchantMapperUtil.fromEntity(createdMerchantEntity);

    }
}
