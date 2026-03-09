package com.ibk.customer.membership.dao;

import com.ibk.customer.membership.vo.MembershipVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MembershipMapper {

    void insert(MembershipVo membership);

    MembershipVo findByCustomerId(Long customerId);

    void updateGrade(MembershipVo membership);
}
