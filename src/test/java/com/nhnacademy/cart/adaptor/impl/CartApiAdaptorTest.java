package com.nhnacademy.cart.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.cart.exception.CartException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartApiAdaptorTest {

    private static CartApiAdaptor cartApiAdaptor = null;

    @BeforeAll
    static void setUp() {
        ObjectMapper objectMapper = new ObjectMapper();
        cartApiAdaptor = new CartApiAdaptor(objectMapper);
    }

    @Test
    @DisplayName("장바구니 생성 검증")
    void getCart_success() {
        Cart cart = cartApiAdaptor.getCart("nhnacademy", 1000L);

        assertNotNull(cart.getProducts());

        assertAll(
                () -> assertEquals("nhnacademy", cart.getMemberId()),
                () -> assertEquals(1000L, cart.getCartId())
        );
    }

    @Test
    @DisplayName("잘못된 cart-id ")
    void getCart_invalidCartId_failure() {
        assertThrows(CartException.class, () -> cartApiAdaptor.getCart("nhnacademy", 100L));
    }
    
    @Test
    @DisplayName("잘못된 member-id")
    void getCart_invalidMemberId_failure() {
        assertThrows(UnauthorizedException.class, () -> cartApiAdaptor.getCart("marco", 1000L));
    }

}