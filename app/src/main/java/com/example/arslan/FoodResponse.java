package com.example.arslan;

import com.google.gson.annotations.SerializedName;

public class FoodResponse {
    @SerializedName("status")
    public int status;
    
    @SerializedName("product")
    public Product product;

    public static class Product {
        @SerializedName("product_name")
        public String productName;
        
        @SerializedName("nutriments")
        public Nutriments nutriments;
    }

    public static class Nutriments {
        @SerializedName("energy-kcal_100g")
        public Double calories;
        
        @SerializedName("proteins_100g")
        public Double proteins;
        
        @SerializedName("fiber_100g")
        public Double fiber;
        
        @SerializedName("fat_100g")
        public Double fat;
    }
}