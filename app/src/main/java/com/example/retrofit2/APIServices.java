package com.example.retrofit2;

import com.example.retrofit2.model.Category;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface APIServices {
    @GET("categories.php")
    retrofit2.Call<List<Category>> getCategoryAll();
}
