package com.example.ecom.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ecom.ui.components.ProductItem
import com.example.ecom.ui.viewmodel.ProductViewModel

@Composable
fun HomeScreen(navController: NavController, vm: ProductViewModel = ProductViewModel()) {

    Column {

        Text(
            "Discover Products",
            fontSize = 26.sp,
            modifier = Modifier.padding(16.dp)
        )

        LazyVerticalGrid(columns = GridCells.Fixed(2)) {

            items(vm.productList) { product ->

                ProductItem(product) {
                    navController.navigate(
                        "detail/${product.image}/${product.title}/${product.price}/${product.description}"
                    )
                }
            }
        }
    }
}

