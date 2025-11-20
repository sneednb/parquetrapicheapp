package com.example.parqueeltrapiche.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.parqueeltrapiche.R
import com.example.parqueeltrapiche.ui.components.ButtonBack
import com.example.parqueeltrapiche.ui.components.ProductItem
import com.example.parqueeltrapiche.viewmodel.AvistamientoDeAveViewModel

@Composable
fun AvistamientoDeAve(paddingValues: PaddingValues,
                      navController: NavHostController,
                      viewModel: AvistamientoDeAveViewModel = viewModel()) {

    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White,
                        Color.White
                    )
                )
            )

    ) {
        Image(
            painterResource(id = R.drawable.garza),
            contentDescription = "imagen de fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                ButtonBack(navController)
                Text(
                    text = "AVISTAMIENTO DE AVE",
                    style = TextStyle(
                        fontSize = 25.sp,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
            }

            if (uiState.isLoading) {
                item {
                    CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                }
            } else {
                items(uiState.Aves) { ave ->
                    ProductItem(ave = ave, onClick = {})
                }
            }

            item {
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAvistamientoDeAve() {
    AvistamientoDeAve(
        paddingValues = PaddingValues(),
        navController = rememberNavController()
    )
}
