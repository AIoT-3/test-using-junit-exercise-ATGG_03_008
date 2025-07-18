package com.nhnacademy.login.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

class LoginApiAdaptorTest {

    private static final Logger log = LoggerFactory.getLogger(LoginApiAdaptorTest.class);
    private static LoginApiAdaptor loginApiAdaptor = null;

    @BeforeAll
    static void setUp() {
        ObjectMapper objectMapper = new ObjectMapper();
        loginApiAdaptor = new LoginApiAdaptor(objectMapper);
    }

    @Test
    @DisplayName("로그인 성공 테스트")
    void doLogin_success() {
        LoginRequest loginRequest = new LoginRequest("nhnacademy", "1234");
        LoginResponse loginResponse = loginApiAdaptor.doLogin(loginRequest);
        log.debug("Login response: {}", loginResponse);
    }

    @Test
    @DisplayName("잘못된 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithInvalidCredentials() {
        LoginRequest loginRequest = new LoginRequest("wronguser", "wrongpass");
        assertThrows(UnauthorizedException.class, () -> loginApiAdaptor.doLogin(loginRequest));
    }

    @Test
    @DisplayName("빈 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithEmptyCredentials() {
        LoginRequest loginRequest = new LoginRequest("", "");
        assertThrows(UnauthorizedException.class, () -> loginApiAdaptor.doLogin(loginRequest));
    }

    @Test
    @DisplayName("null 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithNullCredentials() {
        LoginRequest loginRequest = new LoginRequest(null, null);
        assertThrows(UnauthorizedException.class, () -> loginApiAdaptor.doLogin(loginRequest));
    }

}