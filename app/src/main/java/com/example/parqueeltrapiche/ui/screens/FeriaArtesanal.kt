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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.parqueeltrapiche.R
import com.example.parqueeltrapiche.data.feria
import com.example.parqueeltrapiche.ui.components.BotonMapa
import com.example.parqueeltrapiche.ui.components.ButtonBack
import com.example.parqueeltrapiche.ui.components.CardFeria


@Composable
fun FeriaArtesanal(paddingValues: PaddingValues,
                   navController: NavHostController){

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
            painter = painterResource(id = R.drawable.madera),
            contentDescription = "EMPANADA",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.6f))
        )

        LazyColumn (
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            item {
                ButtonBack(navController)

                Text(
                    text = "FERIA ARTESANAL",
                    style = TextStyle(
                        fontSize = 35.sp,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        shadow = Shadow(
                            color = Color.Gray,
                            offset = Offset(1f, 1f),
                            blurRadius = 7f
                        ),
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(30.dp))
                Text(
                    text = "Aqui podran pasear y disfrutar de la pasion de cada artesano que se dedica a diario a " +
                            "a realizar sus trabajo manipulanto y confeccionando productos unicos ",

                    textAlign = TextAlign.Left,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = TextStyle(
                        fontSize = 20.sp,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        shadow = Shadow(
                            color = Color.Gray

                )))
                Spacer(modifier = Modifier.height(80.dp))

            }
            item{
                LazyRow() {
                    items(feria){
                        f -> CardFeria(f)
                    }

                }
                Spacer(modifier = Modifier.height(150.dp))
                BotonMapa()
            }
        }
    }
}