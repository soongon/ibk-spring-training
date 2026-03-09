package com.ibk.customer.membership.bio;

import com.ibk.customer.membership.biz.MembershipBiz;
import com.ibk.customer.membership.vo.MembershipVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 멤버십 BIO (Business Inter-Operation)
 * IBK POST 시스템의 BIO 계층 역할:
 *   - 다른 도메인(고객)에서 멤버십 도메인의 기능을 호출할 때 사용
 *   - 도메인 간 직접 의존 대신 BIO를 통해 간접 호출
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MembershipBio {

    private final MembershipBiz membershipBiz;

    /**
     * 고객 등록 시 멤버십 자동 발급
     * CustomerSvcImpl에서 호출됨
     */
    public MembershipVo issueForNewCustomer(Long customerId) {
        log.info("[BIO] 신규 고객 멤버십 발급 요청: customerId={}", customerId);
        return membershipBiz.issueMembership(customerId);
    }
}
