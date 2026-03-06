package com.example.arslan;

import com.google.gson.annotations.SerializedName;

public class FruitResponse {
    @SerializedName("name")
    public String name;
    
    @SerializedName("nutritions")
    public Nutritions nutritions;

    public static class Nutritions {
        @SerializedName("calories")
        public Double calories;
        
        @SerializedName("protein")
        public Double protein;
        
        @SerializedName("fat")
        public Double fat;
        
        @SerializedName("carbohydrates")
        public Double carbohydrates;
        
        @SerializedName("sugar")
        public Double sugar;
    }
}