package com.ibk.customer.svc;

import com.ibk.customer.biz.CustomerBiz;
import com.ibk.customer.dto.CustomerSearchDto;
import com.ibk.customer.vo.CustomerVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 고객 서비스 구현체 (SVC)
 * IBK POST 시스템의 SVC 계층과 동일한 역할:
 *   - 트랜잭션 경계 설정 (Part 2에서 @Transactional 추가 예정)
 *   - BIZ 호출 오케스트레이션
 *   - 필요 시 여러 BIZ를 조합
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerSvcImpl implements ICustomerSvc {

    private final CustomerBiz customerBiz;

    @Override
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
    public CustomerVo registerCustomer(CustomerVo customer) {
        log.info("고객 등록 요청: {}", customer.getName());
        return customerBiz.registerCustomer(customer);
    }

    @Override
    public CustomerVo updateCustomer(Long id, CustomerVo customer) {
        log.info("고객 수정 요청: ID={}", id);
        return customerBiz.updateCustomer(id, customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        log.info("고객 삭제 요청: ID={}", id);
        customerBiz.deleteCustomer(id);
    }
}
