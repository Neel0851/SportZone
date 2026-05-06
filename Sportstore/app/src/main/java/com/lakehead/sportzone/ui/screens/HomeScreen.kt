package com.lakehead.sportzone.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.lakehead.sportzone.data.Product
import com.lakehead.sportzone.data.ProductRepository
import com.lakehead.sportzone.ui.components.CategoryChip
import com.lakehead.sportzone.ui.components.ProductCard
import com.lakehead.sportzone.ui.theme.OrangePrimary
import com.lakehead.sportzone.ui.theme.WhiteBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onProductClick: (Int) -> Unit,
    onAddToCart: (Product) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("Lifestyle") }
    val categories = listOf("Lifestyle", "Basketball", "Running", "Soccer", "Tennis")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("SportZone", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = WhiteBackground
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(WhiteBackground)
        ) {
            // Promo Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = OrangePrimary)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "New Release",
                            style = MaterialTheme.typography.labelLarge,
                            color = WhiteBackground.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "Nike Air Max\nPre-Day",
                            style = MaterialTheme.typography.headlineSmall,
                            color = WhiteBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { onProductClick(1) },
                            colors = ButtonDefaults.buttonColors(containerColor = WhiteBackground),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Shop Now", color = OrangePrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                    // Image placeholder would go here
                    Box(modifier = Modifier.size(100.dp).background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(8.dp)))
                }
            }

            // Categories
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    CategoryChip(
                        category = category,
                        isSelected = selectedCategory == category,
                        onSelected = { selectedCategory = category }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // New Arrivals Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "New Arrivals",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                TextButton(onClick = { }) {
                    Text("See all", color = OrangePrimary)
                }
            }

            // Product Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                val filteredProducts = if (selectedCategory == "Lifestyle") {
                    ProductRepository.products
                } else {
                    ProductRepository.products.filter { it.category == selectedCategory }
                }

                items(filteredProducts) { product ->
                    ProductCard(
                        product = product,
                        onProductClick = onProductClick,
                        onAddToCart = onAddToCart
                    )
                }
            }
        }
    }
}
