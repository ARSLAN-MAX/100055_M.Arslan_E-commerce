package com.example.arslan;

import android.content.Intent;
import android.graphics.Color;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.arslan.databinding.ActivityCheckoutBinding;
import java.util.List;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    private ActivityCheckoutBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        checkShippingAddress();
        loadPaymentMethods();
        calculateBill();

        binding.btnConfirmPayment.setOnClickListener(v -> {
            if (!AddressManager.getInstance().hasAddress()) {
                Toast.makeText(this, "Please add a shipping address first!", Toast.LENGTH_LONG).show();
                return;
            }
            
            int selectedId = binding.rgPaymentMethods.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            } else {
                // Navigate to Receipt Activity
                Intent intent = new Intent(CheckoutActivity.this, ReceiptActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void checkShippingAddress() {
        if (AddressManager.getInstance().hasAddress()) {
            binding.tvFullAddress.setText(AddressManager.getInstance().getAddress());
            binding.tvAddressWarning.setVisibility(View.GONE);
            binding.btnConfirmPayment.setEnabled(true);
            binding.btnConfirmPayment.setAlpha(1.0f);
        } else {
            binding.tvFullAddress.setText("No shipping address found.");
            binding.tvAddressWarning.setVisibility(View.VISIBLE);
            binding.btnConfirmPayment.setEnabled(false);
            binding.btnConfirmPayment.setAlpha(0.5f);
        }
    }

    private void loadPaymentMethods() {
        List<String> methods = PaymentManager.getInstance().getBoundMethods();
        if (methods.isEmpty()) {
            binding.tvNoPaymentMethod.setVisibility(View.VISIBLE);
            if (AddressManager.getInstance().hasAddress()) {
                binding.btnConfirmPayment.setEnabled(false);
                binding.btnConfirmPayment.setAlpha(0.5f);
            }
        } else {
            binding.tvNoPaymentMethod.setVisibility(View.GONE);
            binding.rgPaymentMethods.removeAllViews();
            for (int i = 0; i < methods.size(); i++) {
                RadioButton rb = new RadioButton(this);
                rb.setText(methods.get(i));
                rb.setTextColor(getResources().getColor(R.color.text_main));
                rb.setButtonTintList(ColorStateList.valueOf(getResources().getColor(R.color.primary)));
                rb.setPadding(10, 20, 10, 20);
                binding.rgPaymentMethods.addView(rb);
                if (i == 0) rb.setChecked(true);
            }
        }
    }

    private void calculateBill() {
        double subtotal = CartManager.getInstance().getTotalPrice();
        double shipping = (subtotal >= 100) ? 0.0 : 10.0;
        double total = subtotal + shipping;

        binding.tvSubtotal.setText(String.format(Locale.getDefault(), "$%.2f", subtotal));
        
        if (shipping == 0) {
            binding.tvShipping.setText("FREE");
            binding.tvShipping.setTextColor(getResources().getColor(R.color.primary));
        } else {
            binding.tvShipping.setText(String.format(Locale.getDefault(), "$%.2f", shipping));
            binding.tvShipping.setTextColor(getResources().getColor(R.color.accent_red));
        }

        binding.tvTotalCheckout.setText(String.format(Locale.getDefault(), "$%.2f", total));
    }
}
