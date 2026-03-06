package com.example.arslan;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.arslan.databinding.ActivityAddressBinding;

public class AddressActivity extends AppCompatActivity {

    private ActivityAddressBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddressBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        // Setup Country Dropdown
        String[] countries = getResources().getStringArray(R.array.countries_array);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_dropdown_item_1line, countries);
        binding.autoCompleteCountry.setAdapter(adapter);

        binding.btnSaveAddress.setOnClickListener(v -> {
            String country = binding.autoCompleteCountry.getText().toString();
            String city = binding.etCity.getText().toString().trim();
            String street = binding.etStreet.getText().toString().trim();
            String zip = binding.etZipCode.getText().toString().trim();

            if (country.isEmpty() || city.isEmpty() || street.isEmpty()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            } else {
                String fullAddress = street + ", " + city + ", " + country + (zip.isEmpty() ? "" : " (" + zip + ")");
                AddressManager.getInstance().setAddress(fullAddress);
                Toast.makeText(this, "Address Saved Successfully!", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }
}