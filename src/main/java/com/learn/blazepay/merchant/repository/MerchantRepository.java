package com.learn.blazepay.merchant.repository;

import com.learn.blazepay.merchant.entity.MerchantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MerchantRepository extends JpaRepository<MerchantEntity, UUID> {

    public Optional<MerchantEntity> findByEmail(String email);
}
