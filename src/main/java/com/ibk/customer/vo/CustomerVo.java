package com.ibk.customer.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 고객 VO - 내부 비즈니스 로직에서 사용하는 객체
 * IBK POST 시스템에서는 FDD VO Editor로 생성하지만, 실습에서는 Lombok 사용
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerVo {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String status;  // ACTIVE, INACTIVE, SUSPENDED
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
