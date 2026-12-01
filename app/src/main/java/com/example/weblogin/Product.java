package com.example.weblogin;

public class Product {

    private String name;
    private int price;
    private String emoji;
    private int quantity;

    public Product(String name, int price, String emoji) {
        this.name = name;
        this.price = price;
        this.emoji = emoji;
        this.quantity = 0;
    }

    // Get product name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Get product price
    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    // Get product emoji
    public String getEmoji() {
        return emoji;
    }

    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }

    // Get cart quantity
    public int getQuantity() {
        return quantity;
    }

    // Set cart quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
