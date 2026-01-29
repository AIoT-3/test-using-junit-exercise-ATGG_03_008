package com.nhnacademy.cart.adaptor.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;

import com.nhnacademy.cart.domain.Product;
import com.nhnacademy.cart.exception.CartException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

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

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("X-User-ID", memberId)
                .GET()
                .build();

        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            int statusCode = response.statusCode();
            if(statusCode == 200){
                List<Product> productList = objectMapper.readValue(
                        response.body(),
                        new TypeReference<List<Product>>() {}
                );

                Cart cart = new Cart(memberId, cartId);
                productList.forEach(cart::addProduct);
                return cart;

            } else if (statusCode == 401) {
                log.error("인증 실패: 유효하지 않은 memberId = {}", memberId);
                throw new UnauthorizedException();

            } else if (statusCode == 404){
                log.error("조회 실패: 존재하지 않은 cartId = {}", cartId);
                throw new CartException();
            }
            else {
                log.error("API 서버 에러 발생: 상태 코드 {}", statusCode);
                throw new CartException();
            }

        }catch (IOException | InterruptedException e){
            if(e instanceof InterruptedException){
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException("장바구니 조회 중 오류 발생", e);
        }
    }

}
