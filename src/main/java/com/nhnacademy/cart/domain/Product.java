package com.nhnacademy.cart.domain;

public class Product {
    private String productId;
    private String name;
    private int price;
    private int amount;
    private int totalPrice;

    private Product() {

    }

    public Product(String productId, String name, int price, int amount, int totalPrice) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.amount = amount;
        this.totalPrice = totalPrice;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getAmount() {
        return amount;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", amount=" + amount +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
