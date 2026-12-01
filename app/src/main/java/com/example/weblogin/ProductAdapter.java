package com.example.weblogin;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.Toast;
import android.app.AlertDialog;
import android.widget.EditText;

import java.util.ArrayList;

public class ProductAdapter extends ArrayAdapter<Product> {

    public ProductAdapter(Context context, ArrayList<Product> products) {
        super(context, 0, products);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = convertView;

        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(
                    R.layout.item_product,
                    parent,
                    false
            );
        }

        TextView productName = view.findViewById(R.id.txtProductName);
        TextView productPrice = view.findViewById(R.id.txtProductPrice);
        ImageButton btnProductMenu = view.findViewById(R.id.btnProductMenu);

        Product product = getItem(position);

        if (product != null) {

            productName.setText(
                    product.getEmoji() + " " + product.getName()
            );

            productPrice.setText("Rs. " + product.getPrice());
        }

        // Three-dot button opens Popup Menu
        btnProductMenu.setOnClickListener(v -> {
            showPopupMenu(v, position);
        });

        return view;
    }

    // Display Popup Menu
    private void showPopupMenu(View view, int position) {

        PopupMenu popupMenu = new PopupMenu(getContext(), view);

        popupMenu.getMenu().add("View Details");
        popupMenu.getMenu().add("Add to Cart");
        popupMenu.getMenu().add("Edit Product");
        popupMenu.getMenu().add("Delete Product");

        popupMenu.setOnMenuItemClickListener(item -> {

            String selected = item.getTitle().toString();

            Product product = getItem(position);

            if (product == null) {
                return false;
            }

            if (selected.equals("View Details")) {

                Toast.makeText(
                        getContext(),
                        product.getName() + " - Rs. " + product.getPrice(),
                        Toast.LENGTH_LONG
                ).show();

            } else if (selected.equals("Add to Cart")) {

                product.setQuantity(product.getQuantity() + 1);

                Toast.makeText(
                        getContext(),
                        product.getName() + " added to cart!",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (selected.equals("Edit Product")) {

                editProduct(position);

            } else if (selected.equals("Delete Product")) {

                deleteProduct(position);
            }

            return true;
        });

        popupMenu.show();
    }

    // Edit product name
    private void editProduct(int position) {

        Product product = getItem(position);

        if (product == null) return;

        EditText input = new EditText(getContext());
        input.setText(product.getName());
        input.setSingleLine(true);

        new AlertDialog.Builder(getContext())
                .setTitle("Edit Product Name")
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {

                    String newName = input.getText().toString().trim();

                    if (!newName.isEmpty()) {

                        product.setName(newName);
                        notifyDataSetChanged();

                        Toast.makeText(
                                getContext(),
                                "Product updated",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Delete product

    private void deleteProduct(int position) {

        new AlertDialog.Builder(getContext())
                .setTitle("Delete Product")
                .setMessage("Are you sure you want to delete this product?")
                .setPositiveButton("Delete", (dialog, which) -> {

                    Product product = getItem(position);

                    if (product != null) {
                        remove(product);
                        notifyDataSetChanged();

                        Toast.makeText(
                                getContext(),
                                "Product deleted",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

}
