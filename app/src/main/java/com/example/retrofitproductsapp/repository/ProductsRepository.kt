package com.example.retrofitproductsapp.repository

import com.example.retrofitproductsapp.data.remote.RetrofitClient

class ProductsRepository {

    suspend fun getProducts() = RetrofitClient.api.getProducts()
}