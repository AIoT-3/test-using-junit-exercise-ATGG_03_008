package com.nhnacademy.payment.point;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;
import com.nhnacademy.payment.PaymentTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PointPaymentTemplate extends PaymentTemplate {
    Logger log = LoggerFactory.getLogger(PointPaymentTemplate.class);

    public PointPaymentTemplate(LoginAdaptor loginAdaptor, CartAdaptor cartAdaptor, MemberService memberService) {
        super(loginAdaptor, cartAdaptor, memberService);
    }

    @Override
    protected void executePayment(Member member, Cart cart) {
        log.info("Member's point balance before payment: {}", member.getPoint());
        log.info("Payment amount: {}", cart.getTotalPrice());
        member.payWithPoint(cart.getTotalPrice());
        log.info("Member's point balance after payment: {}", member.getPoint());

        //포인트 사용내역 등록
        recordPointUsageHistory(member.getId(), cart.getTotalPrice());
    }

    private void recordPointUsageHistory(String memberId, int amount) {
        log.info("Recording point usage history - Member: {}, Amount: {}", memberId, amount);
    }

}
