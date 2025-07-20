package com.nhnacademy.cart.adaptor;

import com.nhnacademy.cart.domain.Cart;

/** TODO#3-1
 * 장바구니 정보를 조회하기 위한 어댑터 인터페이스입니다.
 * 다양한 데이터 소스나 API 구현을 위한 유연한 확장이 가능하도록 추상화를 제공합니다.
 */
public interface CartAdaptor {
    /**
     * 특정 회원의 장바구니 정보를 조회합니다.
     *
     * @param memberId 장바구니를 조회할 회원의 ID
     * @param cartId   조회할 장바구니의 고유 식별자
     * @return 장바구니 정보가 담긴 Cart 객체
     */
    Cart getCart(String memberId, Long cartId);
}
