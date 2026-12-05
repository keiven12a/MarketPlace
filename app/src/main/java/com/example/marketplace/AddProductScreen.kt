
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marketplace.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(
    onPublishClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    var productName by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Electronics") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val categories = listOf(
        "Electronics",
        "Fashion",
        "Vehicles",
        "Furniture",
        "Books"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text(
                text = "< Back",
                color = NeonCyan,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Sell Your Product",
            style = MaterialTheme.typography.headlineLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Add product details to publish your listing.",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Product image placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(
                    MarketplaceCard,
                    RoundedCornerShape(18.dp)
                )
                .border(
                    1.dp,
                    BorderColor,
                    RoundedCornerShape(18.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "+",
                    fontSize = 38.sp,
                    color = NeonCyan
                )
                Text(
                    text = "Add Product Image",
                    color = SecondaryText,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Product name
        FormLabel("Product Name")

        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Enter product name") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = productFieldColors()
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Category
        FormLabel("Category")

        var categoryExpanded by remember { mutableStateOf(false) }

        ExposedDropdownMenuBox(
            expanded = categoryExpanded,
            onExpandedChange = {
                categoryExpanded = !categoryExpanded
            }
        ) {
            OutlinedTextField(
                value = selectedCategory,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(
                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                    ),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = categoryExpanded
                    )
                },
                shape = RoundedCornerShape(14.dp),
                colors = productFieldColors()
            )

            ExposedDropdownMenu(
                expanded = categoryExpanded,
                onDismissRequest = {
                    categoryExpanded = false
                }
            ) {
                categories.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category) },
                        onClick = {
                            selectedCategory = category
                            categoryExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Price
        FormLabel("Price (ETB)")

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Enter price") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = productFieldColors()
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Description
        FormLabel("Product Description")

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp),
            placeholder = {
                Text("Describe your product...")
            },
            shape = RoundedCornerShape(14.dp),
            colors = productFieldColors()
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Publish button
        Button(
            onClick = onPublishClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = NeonCyan,
                contentColor = MarketplaceBackground
            )
        ) {
            Text(
                text = "Publish Product",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun FormLabel(text: String) {
    Text(
        text = text,
        color = PrimaryText,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp
    )

    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun productFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = NeonCyan,
        unfocusedBorderColor = BorderColor,
        focusedTextColor = PrimaryText,
        unfocusedTextColor = PrimaryText,
        cursorColor = NeonCyan,
        focusedContainerColor = MarketplaceSurface,
        unfocusedContainerColor = MarketplaceSurface,
        focusedPlaceholderColor = SecondaryText,
        unfocusedPlaceholderColor = SecondaryText
    )
