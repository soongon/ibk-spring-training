package com.ibk.customer.settlement.dao;

import com.ibk.customer.settlement.vo.DailySettlementVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface SettlementMapper {

    void insert(DailySettlementVo settlement);

    List<DailySettlementVo> findByDate(@Param("settlementDate") LocalDate date);

    /**
     * 고객별 총 거래금액 조회 (등급 산정용)
     */
    List<DailySettlementVo> sumByCustomer();
}
