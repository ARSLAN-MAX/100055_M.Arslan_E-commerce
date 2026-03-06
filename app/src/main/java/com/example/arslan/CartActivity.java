package com.example.arslan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.arslan.databinding.ActivityCartBinding;
import java.util.List;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private ActivityCartBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCartBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        setupCartList();
        calculateTotal();

        binding.btnBuyNow.setOnClickListener(v -> {
            if (CartManager.getInstance().getCartCount() > 0) {
                startActivity(new Intent(this, CheckoutActivity.class));
            } else {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupCartList() {
        List<Product> cartItems = CartManager.getInstance().getCartItems();
        CartAdapter adapter = new CartAdapter(cartItems, () -> {
            // Recalculate total when an item is removed
            calculateTotal();
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Cart is now empty", Toast.LENGTH_SHORT).show();
            }
        });
        binding.recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewCart.setAdapter(adapter);
    }

    private void calculateTotal() {
        double total = CartManager.getInstance().getTotalPrice();
        binding.tvTotalBill.setText(String.format(Locale.getDefault(), "$%.2f", total));

        if (total >= 100) {
            binding.tvDeliveryInfo.setText("Order qualifies for FREE Delivery!");
            binding.tvDeliveryInfo.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else if (total > 0) {
            double remaining = 100 - total;
            binding.tvDeliveryInfo.setText(String.format(Locale.getDefault(), "Add $%.2f more for FREE delivery", remaining));
            binding.tvDeliveryInfo.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            binding.tvDeliveryInfo.setText("Your cart is empty");
            binding.tvDeliveryInfo.setTextColor(getResources().getColor(android.R.color.darker_gray));
        }
    }
}