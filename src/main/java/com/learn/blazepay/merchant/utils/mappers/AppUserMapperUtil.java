package com.learn.blazepay.merchant.utils.mappers;

import com.learn.blazepay.common.enums.UserRole;
import com.learn.blazepay.merchant.entity.AppUserEntity;
import com.learn.blazepay.merchant.entity.MerchantEntity;
import org.springframework.stereotype.Component;

@Component
public class AppUserMapperUtil {

    public AppUserEntity getAppUserEntity(MerchantEntity merchantEntity,String hashedPassword) {
        final var appUserEntity=new AppUserEntity();
        appUserEntity.setEmail(merchantEntity.getEmail());
        appUserEntity.setMerchant(merchantEntity);
        appUserEntity.setRole(UserRole.OWNER);
        appUserEntity.setPasswordHash(hashedPassword);
        return appUserEntity;
    }
}
