package com.ibk.customer.batch.job;

import com.ibk.customer.settlement.dao.SettlementMapper;
import com.ibk.customer.settlement.vo.DailySettlementVo;
import com.ibk.customer.transaction.dao.TransactionMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.time.LocalDate;
import java.util.List;

/**
 * 일일 거래 집계 배치 Job
 *
 * 처리 흐름:
 *   1. 당일 거래 내역을 고객별로 집계 (SUM, COUNT)
 *   2. 집계 결과를 daily_settlements 테이블에 저장
 *
 * Tasklet 방식 사용 (단순 집계이므로 Chunk보다 적합)
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class DailySettlementJobConfig {

    private final TransactionMapper transactionMapper;
    private final SettlementMapper settlementMapper;

    @Bean
    public Job dailySettlementJob(JobRepository jobRepository, Step settlementStep) {
        return new JobBuilder("dailySettlementJob", jobRepository)
                .start(settlementStep)
                .build();
    }

    @Bean
    public Step settlementStep(JobRepository jobRepository,
                               PlatformTransactionManager transactionManager) {
        return new StepBuilder("settlementStep", jobRepository)
                .tasklet(settlementTasklet(), transactionManager)
                .build();
    }

    @Bean
    public Tasklet settlementTasklet() {
        return (contribution, chunkContext) -> {
            LocalDate targetDate = LocalDate.now();
            log.info("[배치] 일일 정산 시작: {}", targetDate);

            // 1. 고객별 거래 집계
            List<DailySettlementVo> aggregated = transactionMapper.aggregateByDate(targetDate);
            log.info("[배치] 집계 대상 고객 수: {}", aggregated.size());

            // 2. 정산 테이블에 저장
            for (DailySettlementVo settlement : aggregated) {
                settlementMapper.insert(settlement);
                log.debug("[배치] 정산 저장: 고객={}, 금액={}, 건수={}",
                        settlement.getCustomerId(),
                        settlement.getTotalAmount(),
                        settlement.getTransactionCount());
            }

            log.info("[배치] 일일 정산 완료: {}건 처리", aggregated.size());
            return RepeatStatus.FINISHED;
        };
    }
}
