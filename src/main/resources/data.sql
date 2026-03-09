-- 초기 샘플 데이터
INSERT INTO customers (name, email, phone, status) VALUES ('홍길동', 'hong@ibk.co.kr', '010-1234-5678', 'ACTIVE');
INSERT INTO customers (name, email, phone, status) VALUES ('김철수', 'kim@ibk.co.kr', '010-9876-5432', 'ACTIVE');
INSERT INTO customers (name, email, phone, status) VALUES ('이영희', 'lee@ibk.co.kr', '010-5555-6666', 'ACTIVE');
INSERT INTO customers (name, email, phone, status) VALUES ('박지민', 'park@ibk.co.kr', '010-7777-8888', 'INACTIVE');

-- 멤버십 데이터
INSERT INTO memberships (customer_id, grade, points) VALUES (1, 'SILVER', 1500);
INSERT INTO memberships (customer_id, grade, points) VALUES (2, 'BRONZE', 300);
INSERT INTO memberships (customer_id, grade, points) VALUES (3, 'GOLD', 5000);

-- 거래 데이터 (배치 테스트용)
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (1, 500000, 'DEPOSIT', '급여 입금', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (1, -50000, 'WITHDRAW', 'ATM 출금', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (1, -30000, 'TRANSFER', '이체', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (2, 1000000, 'DEPOSIT', '급여 입금', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (2, -200000, 'TRANSFER', '월세 이체', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (3, 3000000, 'DEPOSIT', '상여금', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (3, -100000, 'WITHDRAW', '출금', CURRENT_DATE);
INSERT INTO transactions (customer_id, amount, type, description, transaction_date) VALUES (3, -500000, 'TRANSFER', '투자 이체', CURRENT_DATE);
