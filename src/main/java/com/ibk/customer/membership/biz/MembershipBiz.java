package com.ibk.customer.membership.biz;

import com.ibk.customer.membership.dao.MembershipMapper;
import com.ibk.customer.membership.vo.MembershipVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MembershipBiz {

    private final MembershipMapper membershipMapper;

    public MembershipVo issueMembership(Long customerId) {
        // 이미 멤버십이 있는지 확인
        MembershipVo existing = membershipMapper.findByCustomerId(customerId);
        if (existing != null) {
            log.warn("이미 멤버십 보유 고객: customerId={}", customerId);
            return existing;
        }

        MembershipVo membership = MembershipVo.builder()
                .customerId(customerId)
                .grade("BRONZE")
                .points(0)
                .build();

        membershipMapper.insert(membership);
        log.info("멤버십 발급 완료: customerId={}, grade=BRONZE", customerId);
        return membership;
    }

    public MembershipVo getMembershipByCustomerId(Long customerId) {
        return membershipMapper.findByCustomerId(customerId);
    }
}
