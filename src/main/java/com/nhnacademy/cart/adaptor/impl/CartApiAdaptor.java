package com.nhnacademy.cart.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.cart.domain.Product;
import com.nhnacademy.cart.exception.CartException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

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

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("X-USER-ID", memberId)
                .GET()
                .build();

        try {
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, BodyHandlers.ofString());

            validateResponse(response);

            Cart cart = new Cart(memberId, cartId);
            Product[] products = objectMapper.readValue(response.body(), Product[].class);
            for (Product product : products) {
                cart.addProduct(product);
                log.debug("Product added to cart: {}", product);
            }

            return cart;

        } catch (IOException | InterruptedException e) {
            throw new CartException();
        }
    }

    private void validateResponse(HttpResponse<?> response) {
        int status = response.statusCode();
        if (status == 401) {
            log.debug("Unauthorized access for cart: {}", status);
            throw new UnauthorizedException();
        }
        if (status != 200) {
            log.debug("Failed to get cart: {}", status);
            throw new CartException();
        }
    }

}
