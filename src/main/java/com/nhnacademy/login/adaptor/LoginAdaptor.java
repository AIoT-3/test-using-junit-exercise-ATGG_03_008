package com.nhnacademy.login.adaptor;

import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;

public interface LoginAdaptor {
    LoginResponse doLogin(LoginRequest loginRequest);
}
