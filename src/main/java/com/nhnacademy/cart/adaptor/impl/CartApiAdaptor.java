package com.nhnacademy.cart.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CartApiAdaptor implements CartAdaptor {

    private final static Logger log = LoggerFactory.getLogger(CartApiAdaptor.class);

    private final String API_URL = "http://220.67.216.11:8000";
    private final ObjectMapper objectMapper;

    public CartApiAdaptor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    //TODO#3-2 - 장바구니 api 구현, 테스트 코드 작성 (필수)
    @Override
    public Cart getCart(String memberId, Long cartId) {

        String apiUrl = API_URL + "/api/nhnmart/shopping-cart/" + cartId;

        return null;
    }

}
