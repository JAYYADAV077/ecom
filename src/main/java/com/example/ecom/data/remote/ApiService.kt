package com.example.ecom.data.remote

import com.example.ecom.data.model.Product
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<Product>
}