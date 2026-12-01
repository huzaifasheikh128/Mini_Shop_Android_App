
package com.example.weblogin;

import java.util.ArrayList;

public class ProductData {

    // ArrayList to store all products
    private static final ArrayList<Product> productList =
            new ArrayList<>();

    // Add products when this class is loaded
    static {

        productList.add(
                new Product("Headphones", 2500, "🎧")
        );

        productList.add(
                new Product("Smart Watch", 4500, "⌚")
        );

        productList.add(
                new Product("Sneakers", 3500, "👟")
        );

        productList.add(
                new Product("Backpack", 1800, "🎒")
        );
    }

    // Return the complete product list
    public static ArrayList<Product> getProducts() {
        return productList;
    }
}
