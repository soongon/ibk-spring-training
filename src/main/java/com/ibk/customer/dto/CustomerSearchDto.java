package com.ibk.customer.dto;

import lombok.Data;

/**
 * 고객 검색 조건 DTO
 * 동적 SQL 학습용 - 조건이 있는 항목만 WHERE에 포함됨
 */
@Data
public class CustomerSearchDto {
    private String name;
    private String email;
    private String status;
}
