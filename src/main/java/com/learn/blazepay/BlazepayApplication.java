package com.learn.blazepay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BlazepayApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlazepayApplication.class, args);
	}

}



///TODO
/// Add custome validation for BusinessType in mearchant request dto so no invaild data can be passed
/// REFACTOR ERRORCODE LOGIC


