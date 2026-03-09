package com.ibk.customer.batch.controller;

import com.ibk.customer.batch.scheduler.BatchScheduler;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

/**
 * 배치 수동 실행 + 이력 조회 API
 */
@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class BatchController {

    private final BatchScheduler batchScheduler;
    private final Job dailySettlementJob;
    private final Job membershipGradeJob;
    private final JobExplorer jobExplorer;

    /**
     * 일일 정산 수동 실행
     */
    @PostMapping("/settlement")
    public ResponseEntity<Map<String, String>> runSettlement() {
        batchScheduler.runJob(dailySettlementJob, "dailySettlement");
        return ResponseEntity.ok(Map.of(
                "job", "dailySettlementJob",
                "status", "STARTED",
                "time", LocalDateTime.now().toString()
        ));
    }

    /**
     * 등급 산정 수동 실행
     */
    @PostMapping("/grade")
    public ResponseEntity<Map<String, String>> runGrade() {
        batchScheduler.runJob(membershipGradeJob, "membershipGrade");
        return ResponseEntity.ok(Map.of(
                "job", "membershipGradeJob",
                "status", "STARTED",
                "time", LocalDateTime.now().toString()
        ));
    }

    /**
     * 배치 실행 이력 조회
     */
    @GetMapping("/history")
    public ResponseEntity<List<Map<String, Object>>> getHistory(
            @RequestParam(defaultValue = "dailySettlementJob") String jobName) {

        List<Map<String, Object>> history = new ArrayList<>();
        List<Long> instanceIds = jobExplorer.getJobInstances(jobName, 0, 10)
                .stream()
                .map(instance -> instance.getInstanceId())
                .toList();

        for (Long instanceId : instanceIds) {
            List<JobExecution> executions = jobExplorer.getJobExecutions(
                    jobExplorer.getJobInstance(instanceId));
            for (JobExecution exec : executions) {
                Map<String, Object> record = new LinkedHashMap<>();
                record.put("jobName", jobName);
                record.put("executionId", exec.getId());
                record.put("status", exec.getStatus().toString());
                record.put("startTime", exec.getStartTime());
                record.put("endTime", exec.getEndTime());
                history.add(record);
            }
        }

        return ResponseEntity.ok(history);
    }
}
