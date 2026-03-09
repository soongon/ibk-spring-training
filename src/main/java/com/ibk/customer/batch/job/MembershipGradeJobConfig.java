package com.ibk.customer.batch.job;

import com.ibk.customer.membership.dao.MembershipMapper;
import com.ibk.customer.membership.vo.MembershipVo;
import com.ibk.customer.settlement.dao.SettlementMapper;
import com.ibk.customer.settlement.vo.DailySettlementVo;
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

import java.math.BigDecimal;
import java.util.List;

/**
 * 멤버십 등급 산정 배치 Job
 *
 * 등급 기준:
 *   - GOLD:   총 거래금액 >= 2,000,000원
 *   - SILVER: 총 거래금액 >= 500,000원
 *   - BRONZE: 그 외
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class MembershipGradeJobConfig {

    private static final BigDecimal GOLD_THRESHOLD = new BigDecimal("2000000");
    private static final BigDecimal SILVER_THRESHOLD = new BigDecimal("500000");

    private final SettlementMapper settlementMapper;
    private final MembershipMapper membershipMapper;

    @Bean
    public Job membershipGradeJob(JobRepository jobRepository, Step gradeStep) {
        return new JobBuilder("membershipGradeJob", jobRepository)
                .start(gradeStep)
                .build();
    }

    @Bean
    public Step gradeStep(JobRepository jobRepository,
                          PlatformTransactionManager transactionManager) {
        return new StepBuilder("gradeStep", jobRepository)
                .tasklet(gradeTasklet(), transactionManager)
                .build();
    }

    @Bean
    public Tasklet gradeTasklet() {
        return (contribution, chunkContext) -> {
            log.info("[배치] 멤버십 등급 산정 시작");

            // 1. 고객별 총 거래금액 조회
            List<DailySettlementVo> customerTotals = settlementMapper.sumByCustomer();

            int updated = 0;
            for (DailySettlementVo total : customerTotals) {
                String newGrade = determineGrade(total.getTotalAmount());

                MembershipVo membership = membershipMapper.findByCustomerId(total.getCustomerId());
                if (membership != null && !membership.getGrade().equals(newGrade)) {
                    membership.setGrade(newGrade);
                    membershipMapper.updateGrade(membership);
                    updated++;
                    log.info("[배치] 등급 변경: 고객={}, 거래총액={}, {} → {}",
                            total.getCustomerId(), total.getTotalAmount(),
                            membership.getGrade(), newGrade);
                }
            }

            log.info("[배치] 멤버십 등급 산정 완료: {}건 변경", updated);
            return RepeatStatus.FINISHED;
        };
    }

    private String determineGrade(BigDecimal totalAmount) {
        if (totalAmount == null) return "BRONZE";
        if (totalAmount.compareTo(GOLD_THRESHOLD) >= 0) return "GOLD";
        if (totalAmount.compareTo(SILVER_THRESHOLD) >= 0) return "SILVER";
        return "BRONZE";
    }
}
