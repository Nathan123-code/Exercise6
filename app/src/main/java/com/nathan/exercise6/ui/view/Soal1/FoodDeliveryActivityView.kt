package com.nathan.exercise6.ui.view.Soal1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.nathan.exercise6.R
import com.nathan.exercise6.ui.model.soal1.FoodItem
import java.nio.file.WatchEvent

@Composable
fun FoodItemCard(foodItem: FoodItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = foodItem.imageRes),
                contentDescription = foodItem.name,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = foodItem.name,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = foodItem.price,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEE56A4)
            )
        }
    }
}

@Composable
fun FoodDeliveryActivityView() {

    val foodItems = listOf(
        FoodItem("Zinger Burger", "$2$", R.drawable.burger),
        FoodItem("Roll Paratha", "3$", R.drawable.kebab),
        FoodItem("Tomato Soup", "2$", R.drawable.kare),
        FoodItem("Long Burger", "5$", R.drawable.sandwich),
        FoodItem("Creamy Biscuit", "5$", R.drawable.macaron),
        FoodItem("Cupcake", "3$", R.drawable.cupcake)
    )


    Column(
        modifier = Modifier
            .background(Color(0xFFE5E4E4))
            .statusBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Find your\nFavorite Food",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 32.sp
            )
            Image(
                painter = painterResource(R.drawable.panda_kurir),
                contentDescription = "Panda Kurir",
                modifier = Modifier
                    .weight(1f)
                    .size(120.dp)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = { Text("Search for Food") },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "List Icon"
                    )
                },
                shape = RoundedCornerShape(28.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFEC55A3),
                    unfocusedContainerColor = Color(0xFFEC55A3),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedLeadingIconColor = Color.White,
                    unfocusedLeadingIconColor = Color.White,
                    focusedTrailingIconColor = Color.White,
                    unfocusedTrailingIconColor = Color.White,
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                )
            )
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = "notification icon",
                modifier = Modifier.size(50.dp),
                tint = Color(0xFFEE56A4)
            )
        }

        Box(
            modifier = Modifier
                .background(Color(0xFFF13D99))
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .height(150.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                ) {
                    Text(
                        "Special Deal For\nDecember",
                        fontSize = 28.sp,
                        color = Color.White
                    )
                    Button(
                        onClick = { /*TODO*/ },
                        modifier = Modifier.padding(top = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFFEC55A3)
                        )
                    ) {
                        Text("Buy Now")
                    }
                }
                Image(
                    painter = painterResource(R.drawable.ice_cream),
                    contentDescription = "ice cream"
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Popular Menu",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "View More",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(top = 8.dp),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(foodItems) { foodItem ->
                FoodItemCard(
                    foodItem = foodItem
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun FoodDeliveryPreview() {
    FoodDeliveryActivityView()
}