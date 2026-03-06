package com.example.arslan;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.arslan.databinding.ActivityReceiptBinding;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class ReceiptActivity extends AppCompatActivity {

    private ActivityReceiptBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReceiptBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> goToHome());

        displayReceiptDetails();

        binding.btnDone.setOnClickListener(v -> goToHome());
    }

    private void displayReceiptDetails() {
        // Generate random Order ID and Transaction ID
        String orderId = "#JSK-" + (100000 + new Random().nextInt(900000));
        String txnId = "TXN-" + System.currentTimeMillis() / 1000;
        
        // Date and Time
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy - hh:mm a", Locale.getDefault());
        String currentDateTime = sdf.format(new Date());

        // Estimated Delivery (Current date + 3 days)
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 3);
        SimpleDateFormat deliverySdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        String deliveryDate = deliverySdf.format(calendar.getTime());

        // Fill data
        binding.tvOrderId.setText(orderId);
        binding.tvTransactionId.setText(txnId);
        binding.tvOrderDate.setText(currentDateTime);
        binding.tvEstimatedDelivery.setText(deliveryDate);
        binding.tvCustomerName.setText("Robertson"); // Based on theme
        binding.tvDiscountCode.setText("WELCOME10 (10% OFF)");
        
        if (AddressManager.getInstance().hasAddress()) {
            binding.tvShippingAddress.setText(AddressManager.getInstance().getAddress());
        }

        // Display Items
        List<Product> items = CartManager.getInstance().getCartItems();
        double total = 0;
        
        binding.itemsContainer.removeAllViews();
        for (Product item : items) {
            View itemView = LayoutInflater.from(this).inflate(android.R.layout.simple_list_item_2, null);
            TextView text1 = itemView.findViewById(android.R.id.text1);
            TextView text2 = itemView.findViewById(android.R.id.text2);
            
            text1.setText(item.title);
            text1.setTextColor(ContextCompat.getColor(this, R.color.text_main));
            text1.setTypeface(null, Typeface.BOLD);
            
            text2.setText(String.format(Locale.getDefault(), "$%.2f", item.price));
            text2.setTextColor(ContextCompat.getColor(this, R.color.primary));
            
            binding.itemsContainer.addView(itemView);
            total += item.price;
        }

        double shipping = (total >= 100) ? 0.0 : 10.0;
        double finalTotal = (total + shipping) * 0.9; // Applying 10% discount from WELCOME10
        
        binding.tvTotalPaid.setText(String.format(Locale.getDefault(), "$%.2f", finalTotal));
    }

    private void goToHome() {
        CartManager.getInstance().clearCart();
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        goToHome();
    }
}
