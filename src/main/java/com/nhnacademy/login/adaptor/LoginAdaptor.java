package com.nhnacademy.login.adaptor;

import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;

//TODO#2-1 LoginApi 구현을 위한 Adaptor 인터페이스입니다. 인터페이스를 통해서 다양한 형태의 로그인 API 확장을 위한 추상화
public interface LoginAdaptor {
    LoginResponse doLogin(LoginRequest loginRequest);
}
