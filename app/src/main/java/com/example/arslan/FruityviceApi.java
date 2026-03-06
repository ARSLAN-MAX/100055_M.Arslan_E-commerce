package com.example.arslan;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface FruityviceApi {
    @GET("api/fruit/all")
    Call<List<FruitResponse>> getAllFruits();
}