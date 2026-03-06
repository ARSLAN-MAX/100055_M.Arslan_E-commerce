package com.example.arslan;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.arslan.databinding.ActivityTrackOrderBinding;

public class TrackOrderActivity extends AppCompatActivity {

    private ActivityTrackOrderBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTrackOrderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        binding.btnSearchOrder.setOnClickListener(v -> {
            String orderId = binding.etOrderId.getText().toString().trim();
            if (orderId.isEmpty()) {
                binding.etOrderId.setError("Please enter an ID");
            } else {
                // Simulate tracking search
                binding.cardResult.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Tracking ID: " + orderId, Toast.LENGTH_SHORT).show();
            }
        });
    }
}