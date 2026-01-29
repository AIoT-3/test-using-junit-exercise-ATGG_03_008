package com.nhnacademy.PaymentService;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.adaptor.impl.CartApiAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.cart.domain.Product;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.adaptor.impl.LoginApiAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;
import com.nhnacademy.payment.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


public class PaymentServiceTest {
    @Mock
    LoginAdaptor loginAdaptor;
    @Mock
    CartAdaptor cartAdaptor;
    @Mock
    MemberService memberService;
    @InjectMocks
    PaymentService paymentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        paymentService = new PaymentService(loginAdaptor, cartAdaptor, memberService);
    }

    @Test
    void payWithMoney_success(){
        String memberId = "nhnacademy";
        String password = "1234";

        LoginResponse response = mock(LoginResponse.class);
        when(response.getMemberId()).thenReturn("nhnacademy");
        when(response.getCartId()).thenReturn(1000L);

        when(loginAdaptor.doLogin(any(LoginRequest.class))).thenReturn(response);

        Member member = mock(Member.class);
        when(memberService.getMember("nhnacademy")).thenReturn(member);

        Product p1 = new Product("p1", "상품1", 1000, 2, 2000);
        Product p2 = new Product("p2", "상품2", 500, 3, 1500);

        Cart cart = mock(Cart.class);
        when(cart.getProducts()).thenReturn(List.of(p1,p2));
        when(cartAdaptor.getCart("nhnacademy", 1000L)).thenReturn(cart);

        paymentService.payWithMoney(memberId, password);

        verify(member).payWithMoney(3500);
    }


    @Test
    void payWithPoint_success(){
        String memberId = "nhnacademy";
        String password = "1234";

        LoginResponse response = mock(LoginResponse.class);
        when(response.getMemberId()).thenReturn("nhnacademy");
        when(response.getCartId()).thenReturn(1000L);

        when(loginAdaptor.doLogin(any(LoginRequest.class))).thenReturn(response);

        Member member = mock(Member.class);
        when(memberService.getMember("nhnacademy")).thenReturn(member);

        Product p1 = new Product("p1", "상품1", 1000, 2, 2000);
        Product p2 = new Product("p2", "상품2", 500, 3, 1500);

        Cart cart = mock(Cart.class);
        when(cart.getProducts()).thenReturn(List.of(p1,p2));
        when(cartAdaptor.getCart("nhnacademy", 1000L)).thenReturn(cart);

        paymentService.payWithPoint(memberId, password);

        verify(member).payWithPoint(3500);
    }
}
