package com.example.balancequery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class BalanceQueryApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(BalanceQueryApplication.class, args);
        var restTemplate = context.getBean(RestTemplate.class);

        // Query wilbur's balance
        Balance balance = restTemplate.getForObject("http://localhost:33400/balance?userId=9", Balance.class);
        System.out.println("Wilbur's balance: " + balance.getBalance());

        context.close();
    }

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
    }
}