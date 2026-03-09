-- 고객 테이블
CREATE TABLE IF NOT EXISTS customers (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100)  NOT NULL,
    email       VARCHAR(200)  NOT NULL UNIQUE,
    phone       VARCHAR(20),
    status      VARCHAR(20)   DEFAULT 'ACTIVE',
    created_at  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
);

-- 멤버십 테이블
CREATE TABLE IF NOT EXISTS memberships (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT        NOT NULL,
    grade       VARCHAR(20)   DEFAULT 'BRONZE',
    points      INTEGER       DEFAULT 0,
    issued_at   TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(id)
);

-- 거래 테이블
CREATE TABLE IF NOT EXISTS transactions (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id      BIGINT         NOT NULL,
    amount           DECIMAL(15,2)  NOT NULL,
    type             VARCHAR(20)    NOT NULL,
    description      VARCHAR(500),
    transaction_date DATE           NOT NULL,
    created_at       TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(id)
);

-- 일일 정산 테이블
CREATE TABLE IF NOT EXISTS daily_settlements (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id       BIGINT         NOT NULL,
    settlement_date   DATE           NOT NULL,
    total_amount      DECIMAL(15,2),
    transaction_count INTEGER,
    created_at        TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(id),
    UNIQUE (customer_id, settlement_date)
);
