package com.ibk.customer.svc;

import com.ibk.customer.biz.CustomerBiz;
import com.ibk.customer.dto.CustomerSearchDto;
import com.ibk.customer.membership.bio.MembershipBio;
import com.ibk.customer.vo.CustomerVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 고객 서비스 구현체 (SVC)
 * IBK POST 시스템의 SVC 계층과 동일한 역할:
 *   - 트랜잭션 경계 설정 (@Transactional)
 *   - BIZ 호출 오케스트레이션
 *   - BIO를 통한 타 도메인 연동
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerSvcImpl implements ICustomerSvc {

    private final CustomerBiz customerBiz;
    private final MembershipBio membershipBio;  // 멤버십 도메인 연동 (BIO 패턴)

    @Override
    @Transactional(readOnly = true)
    public List<CustomerVo> getAllCustomers() {
        log.debug("전체 고객 조회 요청");
        return customerBiz.getAllCustomers();
    }

    @Override
    public List<CustomerVo> searchCustomers(CustomerSearchDto searchDto) {
        log.debug("고객 검색 요청: {}", searchDto);
        return customerBiz.searchCustomers(searchDto);
    }

    @Override
    public CustomerVo getCustomerById(Long id) {
        log.debug("고객 단건 조회: ID={}", id);
        return customerBiz.getCustomerById(id);
    }

    @Override
    @Transactional  // 고객 등록 + 멤버십 발급이 하나의 트랜잭션
    public CustomerVo registerCustomer(CustomerVo customer) {
        log.info("고객 등록 요청: {}", customer.getName());

        // 1. 고객 등록
        CustomerVo saved = customerBiz.registerCustomer(customer);

        // 2. 멤버십 자동 발급 (BIO를 통한 타 도메인 호출)
        //    → 멤버십 발급 실패 시 고객 등록도 함께 롤백됨
        membershipBio.issueForNewCustomer(saved.getId());

        return saved;
    }

    @Override
    @Transactional
    public CustomerVo updateCustomer(Long id, CustomerVo customer) {
        log.info("고객 수정 요청: ID={}", id);
        return customerBiz.updateCustomer(id, customer);
    }

    @Override
    @Transactional
    public void deleteCustomer(Long id) {
        log.info("고객 삭제 요청: ID={}", id);
        customerBiz.deleteCustomer(id);
    }
}
