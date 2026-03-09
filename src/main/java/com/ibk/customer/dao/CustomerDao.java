package com.ibk.customer.dao;

import com.ibk.customer.vo.CustomerVo;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 고객 DAO - HashMap 기반 더미 저장소
 * Part 2에서 MyBatis Mapper로 교체 예정
 *
 * IBK POST 시스템에서는 DAO가 SQL을 직접 실행하지만,
 * 여기서는 DB 없이 DI 구조를 먼저 학습하기 위해 in-memory로 구현
 */
@Repository
public class CustomerDao {

    private final Map<Long, CustomerVo> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public CustomerDao() {
        // 초기 샘플 데이터
        save(CustomerVo.builder().name("홍길동").email("hong@ibk.co.kr").phone("010-1234-5678").build());
        save(CustomerVo.builder().name("김철수").email("kim@ibk.co.kr").phone("010-9876-5432").build());
    }

    public List<CustomerVo> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<CustomerVo> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Optional<CustomerVo> findByEmail(String email) {
        return store.values().stream()
                .filter(c -> c.getEmail().equals(email))
                .findFirst();
    }

    public CustomerVo save(CustomerVo customer) {
        if (customer.getId() == null) {
            customer.setId(sequence.getAndIncrement());
            customer.setStatus("ACTIVE");
            customer.setCreatedAt(LocalDateTime.now());
        }
        customer.setUpdatedAt(LocalDateTime.now());
        store.put(customer.getId(), customer);
        return customer;
    }

    public void deleteById(Long id) {
        store.remove(id);
    }
}
