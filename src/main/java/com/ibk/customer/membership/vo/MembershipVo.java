package com.ibk.customer.membership.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MembershipVo {
    private Long id;
    private Long customerId;
    private String grade;       // BRONZE, SILVER, GOLD
    private Integer points;
    private LocalDateTime issuedAt;
}
