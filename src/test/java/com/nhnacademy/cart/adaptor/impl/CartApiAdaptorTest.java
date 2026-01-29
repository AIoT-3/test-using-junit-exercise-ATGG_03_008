package com.nhnacademy.cart.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.cart.exception.CartException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartApiAdaptorTest {

    private static CartApiAdaptor cartApiAdaptor = null;

    @BeforeAll
    static void setUp() {
        cartApiAdaptor = new CartApiAdaptor(new ObjectMapper());
    }


    //TODO#3-3 장바구니 API 테스트 작성

    /**
     * 정상적인 케이스에서 장바구니 조회 테스트
     * 장바구니 생성이 성공하면 products가 null이 아니며,
     * memberId와 cartId가 정확히 일치하는지 검증
     */
    @Test
    @DisplayName("장바구니 생성 검증")
    void getCart_success() {
        String memberId = "nhnacademy";
        Long cartId =1000L;

        Cart cart = cartApiAdaptor.getCart(memberId, cartId);

        assertNotNull(cart);
        assertEquals(memberId, cart.getMemberId());
        assertEquals(cartId, cart.getCartId());
        assertNotNull(cart.getProducts());
    }

    /**
     * 잘못된 cart-id로 장바구니 조회 시 예외 발생 테스트
     * CartException이 발생하는지 검증
     */
    @Test
    @DisplayName("잘못된 cart-id ")
    void getCart_invalidCartId_failure() {
        String memberId = "nhnacademy";
        Long cartId = 10L;

        assertThrows(CartException.class, () -> cartApiAdaptor.getCart(memberId, cartId));
    }

    /**
     * 잘못된 member-id로 장바구니 조회 시 예외 발생 테스트
     * UnauthorizedException이 발생하는지 검증
     */
    @Test
    @DisplayName("잘못된 member-id")
    void getCart_invalidMemberId_failure() {
        String memberId = "kimminseo";
        Long cartId = 1000L;

        Assertions.assertThrows(UnauthorizedException.class, () -> cartApiAdaptor.getCart(memberId, cartId));
    }

}