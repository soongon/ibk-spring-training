package com.ibk.customer.transaction.dao;

import com.ibk.customer.settlement.vo.DailySettlementVo;
import com.ibk.customer.transaction.vo.TransactionVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface TransactionMapper {

    List<TransactionVo> findByDate(@Param("transactionDate") LocalDate date);

    /**
     * 특정 날짜의 고객별 거래 집계 (배치에서 사용)
     */
    List<DailySettlementVo> aggregateByDate(@Param("transactionDate") LocalDate date);
}
