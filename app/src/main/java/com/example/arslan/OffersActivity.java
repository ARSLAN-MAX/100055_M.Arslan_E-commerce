package com.example.arslan;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.arslan.databinding.ActivityOffersBinding;
import java.util.ArrayList;
import java.util.List;

public class OffersActivity extends AppCompatActivity {

    private ActivityOffersBinding binding;
    private OfferAdapter adapter;
    private List<Product> offerProducts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOffersBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        setupRecyclerView();
        loadOffers();
    }

    private void setupRecyclerView() {
        adapter = new OfferAdapter(offerProducts, new OfferAdapter.OnOfferClickListener() {
            @Override
            public void onProductClick(Product product) {
                Toast.makeText(OffersActivity.this, product.title, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAddToCartClick(Product product) {
                CartManager.getInstance().addToCart(product);
                Toast.makeText(OffersActivity.this, "Added to Cart!", Toast.LENGTH_SHORT).show();
            }
        });
        binding.recyclerViewOffers.setLayoutManager(new GridLayoutManager(this, 2));
        binding.recyclerViewOffers.setAdapter(adapter);
    }

    private void loadOffers() {
        // Fetch all products and display them with demo discounts in the adapter
        RetrofitClient.getInstance().getApi().getProducts().enqueue(new retrofit2.Callback<List<Product>>() {
            @Override
            public void onResponse(retrofit2.Call<List<Product>> call, retrofit2.Response<List<Product>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    offerProducts.clear();
                    offerProducts.addAll(response.body());
                    // Add local products too
                    offerProducts.addAll(ProductData.getExtraProducts());
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(retrofit2.Call<List<Product>> call, Throwable t) {
                Toast.makeText(OffersActivity.this, "Failed to load offers", Toast.LENGTH_SHORT).show();
            }
        });
    }
}