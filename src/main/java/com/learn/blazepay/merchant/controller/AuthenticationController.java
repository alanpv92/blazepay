package com.learn.blazepay.merchant.controller;

import com.learn.blazepay.merchant.dto.MerchantRequestDto;
import com.learn.blazepay.merchant.dto.MerchantResponseDto;
import com.learn.blazepay.merchant.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {


    private final AuthenticationService authenticationService;

    @PostMapping
    public ResponseEntity<MerchantResponseDto> register(@RequestBody @Valid MerchantRequestDto merchantRequestDto){
       return ResponseEntity.status(HttpStatus.CREATED).body(authenticationService.registerMerchant(merchantRequestDto));
    }


}
