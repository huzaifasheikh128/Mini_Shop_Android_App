package com.example.weblogin;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ContextMenu;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.AdapterView;
import android.widget.EditText;
import android.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.core.view.GravityCompat;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    ListView listProducts;
    Button btnCart;
    Toolbar toolbar;

    ProductAdapter adapter;

    DrawerLayout drawerLayout;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Connect Navigation Drawer
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);

        toolbar.setNavigationIcon(
                android.R.drawable.ic_menu_sort_by_size
        );

        toolbar.setNavigationOnClickListener(v -> {
            drawerLayout.openDrawer(GravityCompat.START);
        });

        // Handle Navigation Drawer clicks
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.drawer_home) {

                startActivity(new Intent(
                        MainActivity.this,
                        LandingActivity.class
                ));

            } else if (id == R.id.drawer_products) {

                // Already on Products screen

            } else if (id == R.id.drawer_cart) {

                openCart();

            } else if (id == R.id.drawer_profile) {

                startActivity(new Intent(
                        MainActivity.this,
                        ProfileActivity.class
                ));

            } else if (id == R.id.drawer_logout) {

                Intent intent = new Intent(
                        MainActivity.this,
                        LoginActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);
                finish();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // Connect XML views
        listProducts = findViewById(R.id.listProducts);
        btnCart = findViewById(R.id.btnCart);

        // Setup Tab Navigation
        TabLayout shopTabs = findViewById(R.id.shopTabs);

        shopTabs.addTab(shopTabs.newTab().setText("Products"));
        shopTabs.addTab(shopTabs.newTab().setText("Cart"));
        shopTabs.addTab(shopTabs.newTab().setText("Profile"));

        shopTabs.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {

                        if (tab.getPosition() == 1) {

                            openCart();

                        } else if (tab.getPosition() == 2) {

                            Intent intent = new Intent(
                                    MainActivity.this,
                                    ProfileActivity.class
                            );

                            startActivity(intent);
                        }
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                    }
                }
        );

        // Get products from data source
        adapter = new ProductAdapter(
                this,
                ProductData.getProducts()
        );

        // Attach adapter to ListView
        listProducts.setAdapter(adapter);

        // Enable Context Menu for product rows
        listProducts.setLongClickable(true);
        registerForContextMenu(listProducts);

        // Click product to add to cart
        listProducts.setOnItemClickListener(
                (parent, view, position, id) -> {
                    addToCart(position);
                }
        );

        // Open Cart using button
        btnCart.setOnClickListener(v -> {
            openCart();
        });
    }

    // Create Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_options, menu);
        return true;
    }

    // Handle Options Menu selections
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_home) {

            startActivity(new Intent(
                    MainActivity.this,
                    LandingActivity.class
            ));

            return true;

        } else if (id == R.id.action_cart) {

            openCart();
            return true;

        } else if (id == R.id.action_profile) {

            startActivity(new Intent(
                    MainActivity.this,
                    ProfileActivity.class
            ));

            return true;

        } else if (id == R.id.action_logout) {

            Intent intent = new Intent(
                    MainActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Create Context Menu
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View view,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, view, menuInfo);

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) menuInfo;

        Product product = ProductData.getProducts().get(info.position);

        menu.setHeaderTitle(product.getName());

        menu.add(0, 1, 0, "View Details");
        menu.add(0, 2, 1, "Edit Product");
        menu.add(0, 3, 2, "Delete Product");
    }

    // Handle Context Menu selections
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (info == null) {
            return super.onContextItemSelected(item);
        }

        int position = info.position;

        if (item.getItemId() == 1) {

            Product product = ProductData.getProducts().get(position);

            Toast.makeText(
                    this,
                    product.getName() + " - Rs. " + product.getPrice(),
                    Toast.LENGTH_LONG
            ).show();

            return true;

        } else if (item.getItemId() == 2) {

            editProduct(position);
            return true;

        } else if (item.getItemId() == 3) {

            deleteProduct(position);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Edit Product
    private void editProduct(int position) {

        Product product = ProductData.getProducts().get(position);

        EditText input = new EditText(this);
        input.setText(product.getName());
        input.setSingleLine(true);

        new AlertDialog.Builder(this)
                .setTitle("Edit Product Name")
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {

                    String newName = input.getText().toString().trim();

                    if (!newName.isEmpty()) {

                        product.setName(newName);
                        adapter.notifyDataSetChanged();

                        Toast.makeText(
                                this,
                                "Product updated",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Delete Product
    private void deleteProduct(int position) {

        new AlertDialog.Builder(this)
                .setTitle("Delete Product")
                .setMessage("Are you sure you want to delete this product?")
                .setPositiveButton("Delete", (dialog, which) -> {

                    ProductData.getProducts().remove(position);

                    adapter.notifyDataSetChanged();

                    Toast.makeText(
                            this,
                            "Product deleted",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Open Shopping Cart
    private void openCart() {

        Intent intent = new Intent(
                MainActivity.this,
                CartActivity.class
        );

        startActivity(intent);
    }

    // Add selected product to cart
    void addToCart(int productIndex) {

        Product product = ProductData.getProducts().get(productIndex);

        product.setQuantity(product.getQuantity() + 1);

        Toast.makeText(
                this,
                product.getName() + " added to cart!",
                Toast.LENGTH_SHORT
        ).show();
    }

    // Close drawer when Back button is pressed
    @Override
    public void onBackPressed() {

        if (drawerLayout != null &&
                drawerLayout.isDrawerOpen(GravityCompat.START)) {

            drawerLayout.closeDrawer(GravityCompat.START);

        } else {
            super.onBackPressed();
        }
    }
}
