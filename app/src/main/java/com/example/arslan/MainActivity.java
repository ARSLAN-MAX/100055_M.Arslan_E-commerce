package com.example.arslan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

import com.example.arslan.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private ActivityMainBinding binding;
    private ProductAdapter adapter;
    private final List<Product> productList = new ArrayList<>();
    private FakeStoreApi api;

    // Sliding Banner logic
    private final Handler bannerHandler = new Handler(Looper.getMainLooper());
    private Runnable bannerRunnable;
    private final List<BannerAdapter.BannerItem> bannerList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            binding = ActivityMainBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());

            setupRetrofit();
            setupBanner();
            setupRecyclerView();
            setupNavigation();
            fetchProducts();

            binding.headerSearchContainer.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, SearchActivity.class));
            });
        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate", e);
            Toast.makeText(this, "App initialization error", Toast.LENGTH_LONG).show();
        }
    }

    private void setupBanner() {
        bannerList.clear();
        // Updated banner texts as requested
        bannerList.add(new BannerAdapter.BannerItem("50% off", R.drawable.banner1));
        bannerList.add(new BannerAdapter.BannerItem("Big Sale Live", R.drawable.banner2));
        bannerList.add(new BannerAdapter.BannerItem("Mega Sale", R.drawable.banner3));
        bannerList.add(new BannerAdapter.BannerItem("Shop Now & Save", R.drawable.banner4));

        BannerAdapter bannerAdapter = new BannerAdapter(bannerList);
        binding.bannerViewPager.setAdapter(bannerAdapter);

        bannerRunnable = new Runnable() {
            @Override
            public void run() {
                if (binding != null && !bannerList.isEmpty()) {
                    int currentItem = binding.bannerViewPager.getCurrentItem();
                    int nextItem = (currentItem + 1) % bannerList.size();
                    binding.bannerViewPager.setCurrentItem(nextItem, true);
                    bannerHandler.postDelayed(this, 5000);
                }
            }
        };
    }

    private void startBannerAutoSlide() {
        if (bannerRunnable != null) {
            bannerHandler.removeCallbacks(bannerRunnable);
            bannerHandler.postDelayed(bannerRunnable, 5000);
        }
    }

    private void stopBannerAutoSlide() {
        if (bannerRunnable != null) {
            bannerHandler.removeCallbacks(bannerRunnable);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        startBannerAutoSlide();
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopBannerAutoSlide();
    }

    private void setupNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                return true;
            } else if (itemId == R.id.nav_cart) {
                startActivity(new Intent(MainActivity.this, CartActivity.class));
                return true;
            } else if (itemId == R.id.nav_offers) {
                startActivity(new Intent(MainActivity.this, OffersActivity.class));
                return true;
            }
            return false;
        });
    }

    private void setupRecyclerView() {
        adapter = new ProductAdapter(productList, new ProductAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                Toast.makeText(MainActivity.this, product.title, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAddToCartClick(Product product) {
                CartManager.getInstance().addToCart(product);
                Toast.makeText(MainActivity.this, "Added to Cart!", Toast.LENGTH_SHORT).show();
            }
        });
        binding.recyclerViewProducts.setLayoutManager(new GridLayoutManager(this, 2));
        binding.recyclerViewProducts.setAdapter(adapter);
    }

    private void setupRetrofit() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://fakestoreapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        api = retrofit.create(FakeStoreApi.class);
    }

    private void fetchProducts() {
        if (api == null) return;
        
        api.getProducts().enqueue(new Callback<List<Product>>() {
            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {
                productList.clear();
                if (response.isSuccessful() && response.body() != null) {
                    productList.addAll(response.body());
                }
                productList.addAll(ProductData.getExtraProducts());
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                productList.clear();
                productList.addAll(ProductData.getExtraProducts());
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        stopBannerAutoSlide();
        binding = null;
        super.onDestroy();
    }
}
