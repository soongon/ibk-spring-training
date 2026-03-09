package com.ibk.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling  // Part 3: 배치 스케줄링 활성화
public class IbkCustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(IbkCustomerServiceApplication.class, args);
    }
}
