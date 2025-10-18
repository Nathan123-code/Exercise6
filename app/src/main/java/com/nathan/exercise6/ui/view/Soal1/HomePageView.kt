package com.nathan.exercise6.ui.view.Soal1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.nathan.exercise6.R
import com.nathan.exercise6.ui.route.Screen
import com.nathan.exercise6.ui.viewmodel.HomeViewModel


@Composable
fun InfoCard(
    title: String,
    subtitle: String,
    imageRes: Int,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .height(240.dp)
            .width(180.dp)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                title, fontWeight = FontWeight.Bold, fontSize = 20.sp
            )
            Text(
                subtitle, fontSize = 14.sp, color = Color.Gray
            )
            Spacer(modifier = Modifier.height(16.dp))
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .padding(top = 8.dp),
                contentScale = ContentScale.Fit,
                alignment = Alignment.BottomEnd
            )
        }
    }
}

@Composable
fun HomePageView(navController: NavHostController, viewModel: HomeViewModel) {

    val title = viewModel.title.collectAsState()

    LazyColumn(
        modifier = Modifier
            .background(Color(0xFFE5E4E4))
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    title.value, fontSize = 20.sp
                )
                Image(
                    painter = painterResource(R.drawable.ellipse_1),
                    contentDescription = "logo",
                    modifier = Modifier.size(50.dp)
                )
            }
        }
        item {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = { Text("Search for Vegetables") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search, contentDescription = "Search Icon"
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
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                )
            )
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { /*TODO*/ },
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC55A3))
                ) {
                    Text("Restaurants")
                }
                Button(
                    onClick = { /*TODO*/ },
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5D3E5))
                ) {
                    Text("Deals", color = Color(0xFFEC55A3))
                }
                Button(
                    onClick = { /*TODO*/ },
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5D3E5))
                ) {
                    Text("Track Order", color = Color(0xFFEC55A3))
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                InfoCard(
                    title = "Food Delivery",
                    subtitle = "Delivery from 99$",
                    imageRes = R.drawable.panda_burger,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        navController.navigate(Screen.FoodDelivery.route)
                    }
                )
                InfoCard(
                    title = "Pandamart",
                    subtitle = "New users $10 off",
                    imageRes = R.drawable.panda_belanja,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        navController.navigate(Screen.PandaMart.route)
                    }
                )
            }
        }
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "Restaurant Available Now!", fontSize = 20.sp, fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Image(
                painter = painterResource(R.drawable.pizza),
                contentDescription = "pizza",
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun HomePagePreview() {
    val navController = rememberNavController()
    val viewModel: HomeViewModel = viewModel()
    HomePageView(navController = navController, viewModel = viewModel)
}