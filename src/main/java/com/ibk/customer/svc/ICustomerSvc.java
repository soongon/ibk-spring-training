package com.ibk.customer.svc;

import com.ibk.customer.dto.CustomerSearchDto;
import com.ibk.customer.vo.CustomerVo;

import java.util.List;

/**
 * 고객 서비스 인터페이스 (ISVC)
 * IBK POST 시스템의 ISVC 계층: 서비스 계약을 인터페이스로 정의
 * - SVC 구현체를 교체하더라도 Controller에 영향 없음
 * - 테스트 시 Mock 구현체로 대체 가능
 */
public interface ICustomerSvc {

    List<CustomerVo> getAllCustomers();

    List<CustomerVo> searchCustomers(CustomerSearchDto searchDto);

    CustomerVo getCustomerById(Long id);

    CustomerVo registerCustomer(CustomerVo customer);

    CustomerVo updateCustomer(Long id, CustomerVo customer);

    void deleteCustomer(Long id);
}
