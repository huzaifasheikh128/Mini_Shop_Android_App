# Mini Shop Android Application

## Project Overview

Mini Shop is an Android shopping application developed using Java and XML in Android Studio. It allows users to browse products, add products to a shopping cart, manage products, and navigate between different application screens.

This project was initially developed for Mobile Application Development Assignment 2 and extended for Assignment 3.

## Technologies Used

- Java
- XML
- Android Studio
- Android SDK
- ListView and Custom ArrayAdapter
- ArrayList for internal product data
- Android Menus
- Material Components

## Main Features

### Assignment 2 Features

- Splash Screen
- Login and Registration
- Forgot Password and Reset Password
- Landing Page
- Product Listing
- Shopping Cart
- Profile Screen
- Light and Dark Theme Support

### Assignment 3 Features

1. **Custom Adapter:** Displays products using a custom ListView and ArrayAdapter.
2. **Internal Data Source:** Stores product information using an ArrayList of Product objects.
3. **Options Menu:** Provides navigation and logout options.
4. **Context Menu:** Opens when the user long-presses a product.
5. **Popup Menu:** Opens through the three-dot button beside each product.
6. **Tab Navigation:** Provides Products, Cart and Profile tabs.
7. **Navigation Drawer:** Provides navigation to Home, Products, Cart, Profile and Logout.
8. **Product Management:** Supports viewing, editing and deleting products.
9. **Shopping Cart:** Supports adding products, tracking quantities, calculating totals and clearing the cart.

## Product Information

The application initially contains four products:

| Product | Price |
|---|---:|
| Headphones | Rs. 2500 |
| Smart Watch | Rs. 4500 |
| Sneakers | Rs. 3500 |
| Backpack | Rs. 1800 |

## Project Structure

- `MainActivity.java` – Main product screen and navigation.
- `Product.java` – Product model class.
- `ProductData.java` – Internal product data source.
- `ProductAdapter.java` – Custom ListView adapter and Popup Menu.
- `CartActivity.java` – Shopping cart functionality.
- `item_product.xml` – Custom product row layout.
- `menu_options.xml` – Options Menu.
- `drawer_menu.xml` – Navigation Drawer menu.

## How to Run

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Run the application on an Android emulator or physical device.

## GitHub Repository

https://github.com/huzaifasheikh128/Mini_Shop_Android_App
