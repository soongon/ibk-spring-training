package com.ibk.customer.dao;

import com.ibk.customer.dto.CustomerSearchDto;
import com.ibk.customer.vo.CustomerVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 고객 MyBatis Mapper 인터페이스
 * 기존 HashMap 기반 CustomerDao를 대체
 * XML Mapper (CustomerMapper.xml)의 SQL과 매핑됨
 */
@Mapper
public interface CustomerMapper {

    List<CustomerVo> findAll();

    CustomerVo findById(Long id);

    CustomerVo findByEmail(String email);

    void insert(CustomerVo customer);

    void update(CustomerVo customer);

    void deleteById(Long id);

    List<CustomerVo> search(CustomerSearchDto searchDto);
}
