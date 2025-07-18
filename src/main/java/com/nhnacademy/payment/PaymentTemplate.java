package com.nhnacademy.payment;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;

public abstract class PaymentTemplate {

    private final LoginAdaptor loginAdaptor;
    private final CartAdaptor cartAdaptor;
    private final MemberService memberService;

    public PaymentTemplate(LoginAdaptor loginAdaptor, CartAdaptor cartAdaptor, MemberService memberService) {
        this.loginAdaptor = loginAdaptor;
        this.cartAdaptor = cartAdaptor;
        this.memberService = memberService;
    }

    public final void pay(String memberId, String password) {
        LoginResponse loginResponse =  loginAdaptor.doLogin(new LoginRequest(memberId, password));
        Member member = memberService.getMember(loginResponse.getMemberId());
        Cart cart = cartAdaptor.getCart(loginResponse.getMemberId(), loginResponse.getCartId());
        executePayment(member, cart);
    }

    protected abstract void executePayment(Member member, Cart cart);

}
