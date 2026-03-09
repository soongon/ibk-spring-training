package com.ibk.customer.batch.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 배치 스케줄러
 *
 * - dailySettlementJob : 매일 23:00 실행 (거래 집계)
 * - membershipGradeJob : 매일 23:30 실행 (등급 산정)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class BatchScheduler {

    private final JobLauncher jobLauncher;
    private final Job dailySettlementJob;
    private final Job membershipGradeJob;

    /**
     * 일일 거래 집계 — 매일 23:00
     */
    @Scheduled(cron = "0 0 23 * * *")
    public void runDailySettlement() {
        log.info("[스케줄러] 일일 정산 배치 시작");
        runJob(dailySettlementJob, "dailySettlement");
    }

    /**
     * 멤버십 등급 산정 — 매일 23:30
     */
    @Scheduled(cron = "0 30 23 * * *")
    public void runMembershipGrade() {
        log.info("[스케줄러] 멤버십 등급 산정 배치 시작");
        runJob(membershipGradeJob, "membershipGrade");
    }

    /**
     * 공통 Job 실행 메서드
     * - 매 실행마다 고유한 JobParameters를 생성하여 재실행 가능하게 함
     * - 실패 시 예외를 잡아 로그로 남김 (스케줄러 중단 방지)
     */
    public void runJob(Job job, String jobName) {
        try {
            JobParameters params = new JobParametersBuilder()
                    .addString("runTime", LocalDateTime.now().toString())
                    .toJobParameters();

            jobLauncher.run(job, params);
            log.info("[스케줄러] {} 완료", jobName);
        } catch (Exception e) {
            log.error("[스케줄러] {} 실패: {}", jobName, e.getMessage(), e);
        }
    }
}
