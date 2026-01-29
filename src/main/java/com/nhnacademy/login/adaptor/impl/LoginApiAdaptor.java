package com.nhnacademy.login.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;

import com.nhnacademy.login.exception.UnauthorizedException;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class LoginApiAdaptor implements LoginAdaptor {

    private static final String API_URL = "http://220.67.216.11:8000";

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    private final ObjectMapper objectMapper = new ObjectMapper();

    
    @Override
    public LoginResponse doLogin(LoginRequest loginRequest) {
        if(StringUtils.isBlank(loginRequest.getUserId()) || StringUtils.isBlank(loginRequest.getUserPassword()))
            throw new UnauthorizedException();
        //TODO#2-2 LoginApi 구현, 테스트 코드(필수) 반드시 작성할 것


        String apiUrl = API_URL + "/api/users/login";


        HttpClient client = HttpClient.newHttpClient();

        try {
            String requesBody = objectMapper.writeValueAsString(loginRequest);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requesBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200){
                return objectMapper.readValue(response.body(), LoginResponse.class);
            }
            if(response.statusCode() == 401){
                throw new UnauthorizedException();
            }
        }catch (IOException | InterruptedException e){
            if(e instanceof  InterruptedException){
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException(e);
        }

        return null;

    }
}
