package com.learn.blazepay.merchant.controller;


import com.learn.blazepay.merchant.dto.ApiKeyRequestDto;
import com.learn.blazepay.merchant.dto.ApiKeyCreationResponseDto;
import com.learn.blazepay.merchant.dto.ApiKeyResponseDto;
import com.learn.blazepay.merchant.service.ApiKeyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api-key/{merchantId}")
@RequiredArgsConstructor
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    @PostMapping
    public ResponseEntity<ApiKeyCreationResponseDto> createApiKey(@PathVariable String merchantId, @RequestBody @Valid ApiKeyRequestDto apiKeyRequestDto) {
      return ResponseEntity.status(HttpStatus.CREATED).body(apiKeyService.createApiKey(merchantId, apiKeyRequestDto));
    }


    @GetMapping
    public ResponseEntity<List<ApiKeyResponseDto>> getApiKeys(@PathVariable UUID merchantId) {
        return ResponseEntity.ok(apiKeyService.getApiKeysForMerchant(merchantId));
    }


    @PostMapping("/revoke/{apiKey}")
    public ResponseEntity<Void> revokeApiKey(@PathVariable UUID merchantId, @PathVariable UUID apiKey) {
        apiKeyService.revokeApiKey(merchantId,apiKey);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/rotate/{apiKey}")
    public ResponseEntity<ApiKeyCreationResponseDto> rotateApiKey(@PathVariable UUID merchantId, @PathVariable UUID apiKey) {
       return ResponseEntity.ok( apiKeyService.rotateApiKey(merchantId,apiKey));
    }


}
