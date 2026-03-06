# Arslan E-Commerce Mobile Application

A professional, high-performance Android E-commerce application built with Java, featuring real-time data fetching, modern UI components, and a seamless shopping experience.

## 🚀 Features

- **Dynamic Home Dashboard**: Personalized user experience with a sleek search interface.
- **Auto-Sliding Promotional Banners**: Smooth transition banners using ViewPager2 for highlighting sales and offers.
- **Hybrid Product Catalog**: Integrates live data from `FakeStoreAPI` with a fallback to local data for offline reliability.
- **Efficient Image Loading**: Optimized image rendering using Glide.
- **Stateful Shopping Cart**: Persistent cart management using the Singleton pattern.
- **Material Design 3**: Modern UI/UX with Material components, card elevations, and rounded layouts.
- **Robust Navigation**: Integrated Bottom Navigation Bar for effortless movement between Home, Offers, Cart, and Profile.

## 🛠 Tech Stack

- **Language**: Java
- **UI Framework**: XML, Material Design 3
- **Networking**: Retrofit 2.0 (REST API)
- **Image Processing**: Glide
- **Architecture**: ViewBinding for null-safe view interactions
- **Data Parsing**: GSON Converter

## 📂 Project Structure

- `MainActivity.java`: The core logic for the home screen and product fetching.
- `BannerAdapter.java`: Manages the automated promotional slider.
- `ProductAdapter.java`: Handles the display of products in a 2-column grid.
- `CartManager.java`: Manages the application's global shopping cart state.
- `ProductData.java`: Provides a robust set of fallback product data.

## 📸 Banner Promotions

- **Mega Sale**: 50% Off deals prominently displayed.
- **Big Sale Live**: Highlighting current active promotions.
- **Summer Arrivals**: Showcasing seasonal inventory.

## ⚙️ Installation & Build

1. Clone the repository.
2. Open in **Android Studio Koala**.
3. Ensure you have the latest **Google Play Services** and **Internet** connection for API data.
4. Sync Gradle and run the `:app` module.

## 📝 Author

**Arslan Project Team**
Developed as a showcase of modern Android development best practices.
