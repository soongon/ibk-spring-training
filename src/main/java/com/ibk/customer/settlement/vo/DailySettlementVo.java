package com.ibk.customer.settlement.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailySettlementVo {
    private Long id;
    private Long customerId;
    private LocalDate settlementDate;
    private BigDecimal totalAmount;
    private Integer transactionCount;
}
