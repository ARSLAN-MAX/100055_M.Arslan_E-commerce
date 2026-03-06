package com.example.arslan;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.arslan.databinding.ActivityPaymentMethodsBinding;

public class PaymentMethodsActivity extends AppCompatActivity {

    private ActivityPaymentMethodsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPaymentMethodsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        loadCustomLogos();
        updateButtonStates();

        binding.btnBindBinance.setOnClickListener(v -> handleBindClick("Binance", binding.btnBindBinance));
        binding.btnBindOKX.setOnClickListener(v -> handleBindClick("OKX", binding.btnBindOKX));
        binding.btnBindBybit.setOnClickListener(v -> handleBindClick("Bybit", binding.btnBindBybit));

        binding.optionCreditCard.setOnClickListener(v -> showVisaDialog());
        
        // Initial refresh for saved UI elements
        for (String method : PaymentManager.getInstance().getBoundMethods()) {
            if (method.contains("Visa")) {
                addCardToUi("User", "424242424242"); 
            }
        }
    }

    private void updateButtonStates() {
        setButtonStyle(binding.btnBindBinance, PaymentManager.getInstance().isMethodBound("Binance"));
        setButtonStyle(binding.btnBindOKX, PaymentManager.getInstance().isMethodBound("OKX"));
        setButtonStyle(binding.btnBindBybit, PaymentManager.getInstance().isMethodBound("Bybit"));
    }

    private void setButtonStyle(Button button, boolean isBound) {
        if (isBound) {
            button.setText("Unbind");
            button.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            button.setText("Bind");
            button.setTextColor(getResources().getColor(R.color.accent_blue));
        }
    }

    private void handleBindClick(String exchange, Button button) {
        if (PaymentManager.getInstance().isMethodBound(exchange)) {
            // Unbind action
            PaymentManager.getInstance().removeMethod(exchange);
            setButtonStyle(button, false);
            Toast.makeText(this, exchange + " unlinked successfully", Toast.LENGTH_SHORT).show();
        } else {
            // Bind action
            showUidDialog(exchange, button);
        }
    }

    private void loadCustomLogos() {
        RequestOptions cropOptions = RequestOptions.circleCropTransform();
        
        Glide.with(this)
                .load("https://cryptologos.cc/logos/binance-coin-bnb-logo.png")
                .apply(cropOptions)
                .placeholder(android.R.drawable.ic_menu_save)
                .into(binding.ivBinanceLogo);

        Glide.with(this)
                .load("https://cryptologos.cc/logos/okb-okb-logo.png")
                .apply(cropOptions)
                .placeholder(android.R.drawable.ic_menu_save)
                .into(binding.ivOkxLogo);

        Glide.with(this)
                .load("https://seeklogo.com/images/B/bybit-logo-47453056F7-seeklogo.com.png")
                .apply(cropOptions)
                .placeholder(android.R.drawable.ic_menu_save)
                .into(binding.ivBybitLogo);
                
        Glide.with(this)
                .load("https://cdn-icons-png.flaticon.com/512/657/657076.png")
                .apply(cropOptions)
                .placeholder(android.R.drawable.ic_menu_agenda)
                .into(binding.ivOtherLogo);
    }

    private void showUidDialog(String exchangeName, Button button) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Bind " + exchangeName);
        View view = getLayoutInflater().inflate(R.layout.dialog_bind_uid, null);
        final EditText etUid = view.findViewById(R.id.etUid);
        etUid.setHint(exchangeName + " UID");
        builder.setView(view);
        builder.setPositiveButton("Bind Now", (dialog, which) -> {
            String uid = etUid.getText().toString().trim();
            if (!uid.isEmpty()) {
                PaymentManager.getInstance().addMethod(exchangeName + " (UID: " + uid + ")");
                setButtonStyle(button, true);
                Toast.makeText(this, exchangeName + " linked successfully!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "UID cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showVisaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_add_visa, null);
        final EditText etName = view.findViewById(R.id.etCardHolder);
        final EditText etNumber = view.findViewById(R.id.etCardNumber);
        
        builder.setView(view);
        builder.setPositiveButton("Save Card", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String number = etNumber.getText().toString().trim();
            
            if (!name.isEmpty() && number.length() >= 12) {
                PaymentManager.getInstance().addMethod("Visa Card (**** " + number.substring(number.length() - 4) + ")");
                addCardToUi(name, number);
                Toast.makeText(this, "Successfully added payment method!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Please enter valid card details", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void addCardToUi(String name, String number) {
        binding.tvSavedMethodsTitle.setVisibility(View.VISIBLE);
        binding.savedCardsContainer.setVisibility(View.VISIBLE);

        View cardView = getLayoutInflater().inflate(R.layout.item_saved_card, binding.savedCardsContainer, false);
        TextView tvName = cardView.findViewById(R.id.tvSavedCardName);
        TextView tvNumber = cardView.findViewById(R.id.tvSavedCardNumber);

        tvName.setText(name + "'s Visa");
        String masked = "**** **** **** " + (number.length() > 4 ? number.substring(number.length() - 4) : "1234");
        tvNumber.setText(masked);

        binding.savedCardsContainer.addView(cardView);
    }
}