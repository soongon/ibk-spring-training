package com.ibk.customer.transaction.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionVo {
    private Long id;
    private Long customerId;
    private BigDecimal amount;
    private String type;          // DEPOSIT, WITHDRAW, TRANSFER
    private String description;
    private LocalDate transactionDate;
    private LocalDateTime createdAt;
}
