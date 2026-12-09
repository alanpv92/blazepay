package com.learn.blazepay.common.utils;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;

@Component
@RequiredArgsConstructor
public class SecureCodeGeneratorUtil {

    private final SecureRandom secureRandom;

    public  String generate(String prefix,int length) {
        byte[] bytes = new byte[length];
        secureRandom.nextBytes(bytes);

        return prefix +
                Base64.getUrlEncoder()
                        .withoutPadding()
                        .encodeToString(bytes);
    }

}
