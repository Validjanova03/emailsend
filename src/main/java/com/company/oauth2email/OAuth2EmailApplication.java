package com.company.oauth2email;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class OAuth2EmailApplication {
    public static void main(String[] args) {
        SpringApplication.run(OAuth2EmailApplication.class, args);
    }
}
