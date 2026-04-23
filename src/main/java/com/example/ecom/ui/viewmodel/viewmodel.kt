package com.example.ecom.ui.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecom.data.model.Product
import com.example.ecom.data.remote.RetrofitInstance
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    var productList by mutableStateOf<List<Product>>(emptyList())
        private set

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            try {
                productList = RetrofitInstance.api.getProducts()
                Log.d("MyTag", "${productList}This is a debug message")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}