package com.ibk.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 고객 DTO - 외부(Controller ↔ Client) 통신용 객체
 * VO와 분리하여 내부 구조 변경이 API에 영향 주지 않도록 함
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String status;
}
