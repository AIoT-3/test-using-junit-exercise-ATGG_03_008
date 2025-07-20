package com.nhnacademy.login.adaptor.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.login.exception.LoginException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class LoginApiAdaptor implements LoginAdaptor {

    private static final String API_URL = "http://220.67.216.11:8000";
    private final ObjectMapper objectMapper;
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    public LoginApiAdaptor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    @Override
    public LoginResponse doLogin(LoginRequest loginRequest) {

        //TODO#2-2 LoginApi 구현, 테스트코드(필수) 반드시 작성할 것

        String apiUrl = API_URL + "/api/users/login";
        String requestBody;

        try {
            requestBody = objectMapper.writeValueAsString(loginRequest);
            log.debug("Login request body: {}", requestBody);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .method("POST", HttpRequest.BodyPublishers.ofString(requestBody))
                .timeout(Duration.ofSeconds(10))
                .build();

        try(HttpClient client = HttpClient.newHttpClient()) {

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            log.debug("Login response status code: {}", response.statusCode());

            if (response.statusCode() != 200) {
                throw new UnauthorizedException();
            }

            String responseJson = response.body();
            LoginResponse loginResponse = objectMapper.readValue(responseJson, LoginResponse.class);
            log.debug("Login response: {}", loginResponse);

            return loginResponse;
        }catch (UnauthorizedException e){
            throw e;
        } catch (Exception e) {
           throw new LoginException();
        }

    }
}
