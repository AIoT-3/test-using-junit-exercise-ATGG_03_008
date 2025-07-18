package com.nhnacademy.payment.cash;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;
import com.nhnacademy.payment.PaymentTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CashPaymentTemplate extends PaymentTemplate {
    Logger log = LoggerFactory.getLogger(CashPaymentTemplate.class);

    public CashPaymentTemplate(LoginAdaptor loginAdaptor, CartAdaptor cartAdaptor, MemberService memberService) {
        super(loginAdaptor, cartAdaptor, memberService);
    }

    @Override
    protected void executePayment(Member member, Cart cart) {
        log.info("Member's balance before payment: {}", member.getMoney());
        log.info("Payment amount: {}", cart.getTotalPrice());
        member.payWithMoney(cart.getTotalPrice());
        log.info("Member's balance after payment: {}", member.getMoney());

        //현금영수증 등록
        registerCashReceipt(member.getEmail(), cart.getTotalPrice());
    }

    private void registerCashReceipt(String email, int money) {
        log.info("Registering cash receipt for member: {}, amount: {}", email, money);
    }

}
