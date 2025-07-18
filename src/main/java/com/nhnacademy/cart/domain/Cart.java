package com.nhnacademy.cart.domain;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final String memberId;
    private final Long cartId;

    private final List<Product> products = new ArrayList<>();

    public Cart(String memberId, Long cartId) {
        this.memberId = memberId;
        this.cartId = cartId;
    }

    public String getMemberId() {
        return memberId;
    }

    public Long getCartId() {
        return cartId;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public int getProductCount() {
        return products.size();
    }

    public List<Product> getProducts() {
        return products;
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        for (Product product : products) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }

}
