package com.example.retrofitproductsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.retrofitproductsapp.data.model.Product
import com.example.retrofitproductsapp.ui.theme.RetrofitProductsAppTheme
import com.example.retrofitproductsapp.ui.viewmodel.ProductsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RetrofitProductsAppTheme {

                val viewModel: ProductsViewModel = viewModel()

                // Llamada a la API al iniciar la pantalla
                LaunchedEffect(Unit) {
                    viewModel.loadProducts()
                }

                ProductsScreen(viewModel)
            }
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)

fun ProductsScreen(viewModel: ProductsViewModel) {
    val products by viewModel.products.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos") }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {

            when {
                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(16.dp)
                    )
                }

                products.isNotEmpty() -> {
                    ProductsList(products)
                }

                else -> {
                    Text(
                        text = "No hay productos disponibles",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ProductsList(products: List<Product>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(products) { product ->
            ProductItem(product)
        }
    }
}

@Composable
fun ProductItem(product: Product) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {

            AsyncImage(
                model = product.image,
                contentDescription = product.name,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(product.name, style = MaterialTheme.typography.titleMedium)
                Text(product.description, style = MaterialTheme.typography.bodyMedium)
                Text("Precio: ${product.price}€", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}