package com.example.arslan;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface OpenFoodFactsApi {
    @GET("api/v0/product/{barcode}.json")
    Call<FoodResponse> getProduct(@Path("barcode") String barcode);
}