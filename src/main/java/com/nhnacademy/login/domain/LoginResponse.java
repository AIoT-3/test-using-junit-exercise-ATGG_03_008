package com.nhnacademy.login.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginResponse {

    private Long cartId;
    private String memberId;
    private String memberName;

    private LoginResponse() {

    }

    public LoginResponse(@JsonProperty("cartId") Long cartId, @JsonProperty("userId") String memberId, @JsonProperty("userName") String memberName) {
        this.cartId = cartId;
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public Long getCartId() {
        return cartId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    @Override
    public String toString() {
        return "LoginResponse{" +
                "cartId=" + cartId +
                ", memberId='" + memberId + '\'' +
                ", memberName='" + memberName + '\'' +
                '}';
    }
}
