# IBK Spring Framework 실습 프로젝트

> IBK 개발자 대상 Spring Framework 교육 실습 자료
> 하나의 프로젝트가 Part 1 → 2 → 3으로 연속 발전하는 구조

## 프로젝트 개요

| 항목 | 내용 |
|------|------|
| 도메인 | 고객(Customer) + 멤버십(Membership) 관리 |
| Java | 21 |
| Spring Boot | 3.2.5 |
| Build | Maven |
| DB | PostgreSQL (운영) / H2 (개발) |

## 단계별 학습 가이드

### Part 1: Spring Core — DI/IoC 기반 계층 구조 (DB 없이)

| Step | 내용 | 핵심 포인트 |
|------|------|------------|
| step01 | 프로젝트 생성 + 기본 구조 | Spring Boot 초기화, pom.xml |
| step02 | VO/DTO 클래스 | 내부(VO)와 외부(DTO) 분리, Lombok |
| step03 | DAO 계층 (더미) | HashMap 기반 in-memory 저장소 |
| step04 | BIZ 계층 | 비즈니스 로직 — 중복 체크, 유효성 검증 |
| step05 | SVC 계층 | 인터페이스(ISVC) + 구현체, 오케스트레이션 |
| step06 | Controller + REST API | CRUD 엔드포인트, VO↔DTO 변환 |
| step07 | 프로파일 & 설정 분리 | dev/prod 프로파일, @Value |

### Part 2: DB 연동 — MyBatis + 트랜잭션 + AOP

| Step | 내용 | 핵심 포인트 |
|------|------|------------|
| step08 | DB 의존성 추가 | MyBatis, PostgreSQL, H2 설정 |
| step09 | 스키마 + 초기 데이터 | schema.sql, data.sql |
| step10 | MyBatis XML Mapper | CustomerMapper.xml — CRUD SQL |
| step11 | DAO → Mapper 전환 | HashMap 제거, @Mapper 인터페이스 |
| step12 | 동적 SQL | `<if>`, `<where>` 활용 검색 |
| step13 | 멤버십 도메인 + BIO | 크로스 도메인 연동 패턴 |
| step14 | @Transactional | 고객+멤버십 트랜잭션, readOnly |
| step15 | AOP | @Before, @Around, @AfterThrowing |

### Part 3: 배치 처리 — Spring Batch + 스케줄링

| Step | 내용 | 핵심 포인트 |
|------|------|------------|
| step16 | Spring Batch 기본 설정 | 의존성, @EnableScheduling |
| step17 | 거래/정산 도메인 추가 | 테이블, VO, Mapper |
| step18 | 거래 집계 배치 Job | Tasklet 방식, 고객별 일일 합산 |
| step19 | 등급 산정 배치 Job | BRONZE/SILVER/GOLD 자동 산정 |
| step20 | 스케줄링 + 수동 실행 API | @Scheduled, 실행 이력 조회 |

## 사용법

### 특정 단계로 이동

```bash
# Step 5로 이동 (SVC 계층까지 완성된 시점)
git checkout step05

# Part 2 시작점으로 이동
git checkout part2-start

# 최종 완성 코드
git checkout main
```

### 실행

```bash
# 개발 모드 (H2 in-memory DB)
mvn spring-boot:run

# H2 콘솔 접속 (Part 2 이후)
# http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:ibkdb
```

### API 테스트

```bash
# 고객 등록
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"name":"홍길동","email":"hong@ibk.co.kr","phone":"010-1234-5678"}'

# 전체 조회
curl http://localhost:8080/api/customers

# 검색 (Part 2, step12~)
curl "http://localhost:8080/api/customers/search?name=홍&status=ACTIVE"

# 배치 수동 실행 (Part 3, step20)
curl -X POST http://localhost:8080/api/batch/settlement
curl -X POST http://localhost:8080/api/batch/grade

# 배치 이력 조회
curl http://localhost:8080/api/batch/history?jobName=dailySettlementJob
```

## 프로젝트 구조 (최종)

```
src/main/java/com/ibk/customer/
├── controller/
│   └── CustomerController.java        # REST API
├── svc/
│   ├── ICustomerSvc.java              # 서비스 인터페이스 (ISVC)
│   └── CustomerSvcImpl.java           # 서비스 구현체
├── biz/
│   └── CustomerBiz.java               # 비즈니스 로직
├── dao/
│   └── CustomerMapper.java            # MyBatis Mapper
├── dto/
│   ├── CustomerDto.java               # 외부 통신용 DTO
│   └── CustomerSearchDto.java         # 검색 조건 DTO
├── vo/
│   └── CustomerVo.java                # 내부 VO
├── membership/
│   ├── dao/MembershipMapper.java
│   ├── biz/MembershipBiz.java
│   ├── bio/MembershipBio.java         # BIO 패턴
│   └── vo/MembershipVo.java
├── transaction/
│   ├── dao/TransactionMapper.java
│   └── vo/TransactionVo.java
├── settlement/
│   ├── dao/SettlementMapper.java
│   └── vo/DailySettlementVo.java
├── batch/
│   ├── job/
│   │   ├── DailySettlementJobConfig.java
│   │   └── MembershipGradeJobConfig.java
│   ├── scheduler/BatchScheduler.java
│   └── controller/BatchController.java
├── aop/
│   ├── LoggingAspect.java
│   └── PerformanceAspect.java
└── IbkCustomerServiceApplication.java

src/main/resources/
├── mapper/
│   ├── CustomerMapper.xml
│   ├── MembershipMapper.xml
│   ├── TransactionMapper.xml
│   └── SettlementMapper.xml
├── schema.sql
├── data.sql
├── application.yml
├── application-dev.yml
└── application-prod.yml
```

## 등급 기준 (Part 3)

| 등급 | 조건 |
|------|------|
| GOLD | 총 거래금액 ≥ 2,000,000원 |
| SILVER | 총 거래금액 ≥ 500,000원 |
| BRONZE | 그 외 |
