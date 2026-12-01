package com.example.weblogin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    TextView txtItems, txtTotal;
    Button btnClearCart, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        txtItems = findViewById(R.id.txtItems);
        txtTotal = findViewById(R.id.txtTotal);
        btnClearCart = findViewById(R.id.btnClearCart);
        btnBack = findViewById(R.id.btnBack);

        showCart();

        // Clear all cart quantities
        btnClearCart.setOnClickListener(v -> {

            ArrayList<Product> products = ProductData.getProducts();

            for (Product product : products) {
                product.setQuantity(0);
            }

            showCart();
        });

        // Return to previous screen
        btnBack.setOnClickListener(v -> finish());
    }

    // Display cart items and calculate total
    void showCart() {

        StringBuilder items = new StringBuilder();
        int total = 0;

        ArrayList<Product> products = ProductData.getProducts();

        for (Product product : products) {

            if (product.getQuantity() > 0) {

                int amount = product.getPrice() * product.getQuantity();

                items.append(product.getName()).append("\n");
                items.append("Quantity: ")
                        .append(product.getQuantity()).append("\n");
                items.append("Price: Rs. ")
                        .append(amount).append("\n\n");

                total += amount;
            }
        }

        if (items.length() == 0) {
            items.append("Your cart is empty");
        }

        txtItems.setText(items.toString());
        txtTotal.setText("Total: Rs. " + total);
    }
}
