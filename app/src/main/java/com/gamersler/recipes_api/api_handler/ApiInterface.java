package com.gamersler.recipes_api.api_handler;

import com.gamersler.recipes_api.Recipes;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiInterface {
    @GET("search")
    Call<Recipes> searchRecipes(@Query("q") String query);
}
