package com.nhnacademy.cart.adaptor;

import com.nhnacademy.cart.domain.Cart;

public interface CartAdaptor {
    Cart getCart(String memberId, Long cartId);
}
