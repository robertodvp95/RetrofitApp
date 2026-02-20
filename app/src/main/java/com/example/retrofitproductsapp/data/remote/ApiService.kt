package com.example.retrofitproductsapp.data.remote

import com.example.retrofitproductsapp.data.model.ProductsResponse
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): ProductsResponse
}