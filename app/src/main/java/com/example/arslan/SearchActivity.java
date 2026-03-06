package com.example.arslan;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.arslan.databinding.ActivitySearchBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SearchActivity extends AppCompatActivity {

    private ActivitySearchBinding binding;
    private ProductAdapter adapter;
    private List<Product> allProducts = new ArrayList<>();
    private List<Product> filteredProducts = new ArrayList<>();
    private List<String> suggestions = new ArrayList<>();
    private ArrayAdapter<String> suggestionAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySearchBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        setupRecyclerView();
        setupSearchView();
        fetchAllProducts();
    }

    private void setupRecyclerView() {
        adapter = new ProductAdapter(filteredProducts, new ProductAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                Toast.makeText(SearchActivity.this, product.title, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAddToCartClick(Product product) {
                CartManager.getInstance().addToCart(product);
                Toast.makeText(SearchActivity.this, "Added to Cart!", Toast.LENGTH_SHORT).show();
            }
        });
        binding.recyclerViewResults.setLayoutManager(new GridLayoutManager(this, 2));
        binding.recyclerViewResults.setAdapter(adapter);

        suggestionAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, suggestions);
        binding.recyclerViewSuggestions.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        // Using a simple ListView style for suggestions inside RV is complex, so let's simplify for now:
        // We'll update the main list directly as you type for "Recommendations"
    }

    private void setupSearchView() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filter(query);
                binding.searchView.clearFocus();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });
    }

    private void fetchAllProducts() {
        // We can get products from a cache or refetch. For now, let's fetch to ensure we have the full list
        RetrofitClient.getInstance().getApi().getProducts().enqueue(new retrofit2.Callback<List<Product>>() {
            @Override
            public void onResponse(retrofit2.Call<List<Product>> call, retrofit2.Response<List<Product>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allProducts.clear();
                    allProducts.addAll(response.body());
                    filteredProducts.clear();
                    filteredProducts.addAll(allProducts);
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(retrofit2.Call<List<Product>> call, Throwable t) {
                Toast.makeText(SearchActivity.this, "Search error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filter(String text) {
        filteredProducts.clear();
        if (text.isEmpty()) {
            filteredProducts.addAll(allProducts);
        } else {
            String query = text.toLowerCase();
            for (Product item : allProducts) {
                if (item.title.toLowerCase().contains(query)) {
                    filteredProducts.add(item);
                }
            }
        }
        
        adapter.notifyDataSetChanged();
        binding.tvNoResults.setVisibility(filteredProducts.isEmpty() ? View.VISIBLE : View.GONE);
    }
}