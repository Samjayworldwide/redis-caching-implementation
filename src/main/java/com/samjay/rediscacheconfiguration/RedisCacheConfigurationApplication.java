package com.samjay.rediscacheconfiguration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisCacheConfigurationApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisCacheConfigurationApplication.class, args);
    }

}
