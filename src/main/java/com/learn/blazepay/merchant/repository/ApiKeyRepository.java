package com.learn.blazepay.merchant.repository;

import com.learn.blazepay.merchant.entity.ApiKeyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKeyEntity, UUID> {

    @Query(
            """
            SELECT apiKey FROM ApiKeyEntity apiKey
            WHERE apiKey.merchant.merchantId= :merchantId           \s
           \s"""
    )
    public List<ApiKeyEntity> findApiKeysForMerchant(@Param("merchantId") UUID merchantId);
}
