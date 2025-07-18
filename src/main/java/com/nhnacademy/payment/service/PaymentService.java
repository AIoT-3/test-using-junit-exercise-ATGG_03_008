package com.nhnacademy.payment.service;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;

public class PaymentService {

    private final LoginAdaptor loginAdaptor;
    private final CartAdaptor cartAdaptor;
    private final MemberService memberService;

    public PaymentService(LoginAdaptor loginAdaptor, CartAdaptor cartAdaptor, MemberService memberService) {
        this.loginAdaptor = loginAdaptor;
        this.cartAdaptor = cartAdaptor;
        this.memberService = memberService;
    }

    public void payWithMoney(String memberId, String password){
        LoginResponse loginResponse =  loginAdaptor.doLogin(new LoginRequest(memberId, password));
        Member member = memberService.getMember(loginResponse.getMemberId());
        Cart cart = cartAdaptor.getCart(loginResponse.getMemberId(), loginResponse.getCartId());
        member.payWithMoney(cart.getTotalPrice());
    }

    public void payWithPoint(String memberId, String password){
        LoginResponse loginResponse =  loginAdaptor.doLogin(new LoginRequest(memberId, password));
        Member member = memberService.getMember(loginResponse.getMemberId());
        Cart cart = cartAdaptor.getCart(loginResponse.getMemberId(), loginResponse.getCartId());
        member.payWithPoint(cart.getTotalPrice());
    }

}
