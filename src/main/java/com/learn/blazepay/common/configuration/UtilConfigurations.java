package com.learn.blazepay.common.configuration;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;

@Configuration
public class UtilConfigurations {

    @Bean
    public SecureRandom secureRandom(){
        return new SecureRandom();
    }
}
