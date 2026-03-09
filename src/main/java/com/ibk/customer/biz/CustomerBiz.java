package com.ibk.customer.biz;

import com.ibk.customer.dao.CustomerMapper;
import com.ibk.customer.dto.CustomerSearchDto;
import com.ibk.customer.vo.CustomerVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 고객 BIZ - 비즈니스 로직 담당
 * IBK POST 시스템의 BIZ 계층과 동일한 역할:
 *   - 데이터 유효성 검증
 *   - 비즈니스 규칙 적용
 *   - DAO(Mapper) 호출
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CustomerBiz {

    private final CustomerMapper customerMapper;  // HashMap DAO → MyBatis Mapper로 교체

    public List<CustomerVo> getAllCustomers() {
        return customerMapper.findAll();
    }

    public List<CustomerVo> searchCustomers(CustomerSearchDto searchDto) {
        return customerMapper.search(searchDto);
    }

    public CustomerVo getCustomerById(Long id) {
        CustomerVo customer = customerMapper.findById(id);
        if (customer == null) {
            throw new IllegalArgumentException("고객을 찾을 수 없습니다. ID: " + id);
        }
        return customer;
    }

    public CustomerVo registerCustomer(CustomerVo customer) {
        // 비즈니스 규칙: 이메일 중복 체크
        validateEmailNotDuplicate(customer.getEmail());

        // 비즈니스 규칙: 필수값 검증
        validateRequired(customer);

        customer.setStatus("ACTIVE");
        log.info("고객 등록 처리: {}", customer.getName());
        customerMapper.insert(customer);
        return customer;  // useGeneratedKeys로 id 자동 세팅됨
    }

    public CustomerVo updateCustomer(Long id, CustomerVo customer) {
        // 기존 고객 존재 확인
        CustomerVo existing = getCustomerById(id);

        // 이메일 변경 시 중복 체크
        if (!existing.getEmail().equals(customer.getEmail())) {
            validateEmailNotDuplicate(customer.getEmail());
        }

        existing.setName(customer.getName());
        existing.setEmail(customer.getEmail());
        existing.setPhone(customer.getPhone());

        customerMapper.update(existing);
        return existing;
    }

    public void deleteCustomer(Long id) {
        // 존재 확인
        getCustomerById(id);
        customerMapper.deleteById(id);
        log.info("고객 삭제 처리: ID={}", id);
    }

    // ── 비즈니스 규칙 메서드 ──

    private void validateEmailNotDuplicate(String email) {
        CustomerVo existing = customerMapper.findByEmail(email);
        if (existing != null) {
            throw new IllegalArgumentException("이미 등록된 이메일입니다: " + email);
        }
    }

    private void validateRequired(CustomerVo customer) {
        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new IllegalArgumentException("고객명은 필수입니다.");
        }
        if (customer.getEmail() == null || customer.getEmail().isBlank()) {
            throw new IllegalArgumentException("이메일은 필수입니다.");
        }
    }
}
