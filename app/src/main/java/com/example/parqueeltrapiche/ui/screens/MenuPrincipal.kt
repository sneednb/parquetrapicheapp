package com.example.parqueeltrapiche.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.parqueeltrapiche.R
import com.example.parqueeltrapiche.ui.Routes
import com.example.parqueeltrapiche.ui.components.Botonactividad
import com.example.parqueeltrapiche.ui.components.ButtonBack

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun Menu(paddingValues: PaddingValues, navController: NavController){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White,
                        Color.Green
                    )
                )
            )

    ){
        Image(
            painterResource(id = R.drawable.bosque),
            contentDescription = "imagen de fondo",
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.6f))
        )
        Spacer(Modifier.height(50.dp))

        LazyColumn (modifier = Modifier.fillMaxSize()

        ){
            item {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Spacer(Modifier.height(30.dp))
                    ButtonBack(navController)

                    Spacer(Modifier.height(35.dp))
                    Text(
                        text = "Actividades del parque",
                        style = TextStyle(
                            fontSize = 34.sp,
                            fontWeight = FontWeight.ExtraBold,
                            background = Color.Transparent,
                            color = Color.White,
                            shadow = Shadow(
                                color = Color.Black,
                                offset = Offset(1f, 1f),
                                blurRadius = 10f
                            )

                        )
                    )

                    Spacer(Modifier.height(70.dp))
                    Botonactividad("PATIO FOODTRUCK", "AVES", navController, Routes.PatioFoodtruck, Routes.AvistamientoDeAve,imagen=Icons.Default.ShoppingCart,imagen2=Icons.Default.DateRange)
                    Spacer(Modifier.height(35.dp))
                    Botonactividad("TREKKING", "FERIA ARTESANAL", navController, Routes.Trekking, Routes.FeriaArtesanal,imagen=Icons.Default.ShoppingCart,imagen2=Icons.Default.DateRange)
                    Spacer(Modifier.height(35.dp))
                    Botonactividad("PIZZERIA ", "PERGOLA CERVECERA", navController, Routes.PizzeriaScreen, Routes.Bienvenida,imagen=Icons.Default.ShoppingCart,imagen2=Icons.Default.DateRange)
                    Spacer(Modifier.height(35.dp))





                }

            }
        }


    }

}

@Preview(showBackground = true)
@Composable
fun PreviewMenu(){
    Menu(paddingValues = PaddingValues(),
    navController = rememberNavController())
}
