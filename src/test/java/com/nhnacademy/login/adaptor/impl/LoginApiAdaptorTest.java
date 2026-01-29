package com.nhnacademy.login.adaptor.impl;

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
        loginApiAdaptor = new LoginApiAdaptor();
    }

    //TODO#2-3 로그인 API TEST 코드작성

    /**
     * 올바른 사용자 인증 정보로 로그인 시도 시 성공하는지 검증하는 테스트
     * 사용자 ID: nhnacademy, 비밀번호: 1234 사용
     */
    @Test
    @DisplayName("로그인 성공 테스트")
    void doLogin_success() {
        LoginRequest request = new LoginRequest("nhnacademy", "1234");

        LoginResponse response = new LoginApiAdaptor().doLogin(request);

        assertNotNull(request);
        log.info("login success response = {}", response);
    }

    /**
     * 잘못된 사용자 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * 존재하지 않는 사용자 정보 사용
     */
    @Test
    @DisplayName("잘못된 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithInvalidCredentials() {
        LoginRequest request = new LoginRequest("kimminseo", "1234");


        assertThrows(UnauthorizedException.class, () -> {
            new LoginApiAdaptor().doLogin(request);
        });
    }

    /**
     * 빈 문자열로 된 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * ID와 비밀번호에 빈 문자열 사용
     */
    @Test
    @DisplayName("빈 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithEmptyCredentials() {
        LoginRequest request = new LoginRequest("", "");

        assertThrows(UnauthorizedException.class, () -> {
            new LoginApiAdaptor().doLogin(request);
        });
    }

    /**
     * null 값의 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * ID와 비밀번호에 null 값 사용
     */
    @Test
    @DisplayName("null 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithNullCredentials() {
        LoginRequest request = new LoginRequest(null, null);

        assertThrows(UnauthorizedException.class, () -> {
            new LoginApiAdaptor().doLogin(request);
        });
    }

}