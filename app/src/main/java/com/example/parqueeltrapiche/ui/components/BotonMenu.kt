package com.example.parqueeltrapiche.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.parqueeltrapiche.ui.Routes
import com.example.parqueeltrapiche.ui.screens.Menu

@Composable
fun Botonactividad(texto: String,texto2: String, navController: NavController, pantalla : String,pantalla2: String, imagen: ImageVector, imagen2: ImageVector) {


    Row (Modifier.fillMaxWidth().padding(horizontal =15.dp),
        horizontalArrangement = Arrangement.SpaceBetween) {

        Button(
            onClick = {
                navController.navigate(pantalla)
            },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .weight(1f)
                .height(140.dp)
                .padding(end = 10.dp),
            colors = ButtonDefaults.buttonColors(Color.DarkGray)


        ) {
            Column (horizontalAlignment = Alignment.CenterHorizontally){

                Text(
                    text = texto,
                    style = TextStyle(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                    )
                )
                Icon(
                    imageVector = imagen
                    , contentDescription = "foodtruck",
                    tint = Color.Green,
                    modifier = Modifier.size(40.dp)
                )
            }


        }
        Button(
            onClick = {
                navController.navigate(pantalla2)
            },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .weight(1f)
                .height(140.dp)
                .padding(end = 10.dp),
            colors = ButtonDefaults.buttonColors(Color.DarkGray)


        ) {
            Column (horizontalAlignment = Alignment.CenterHorizontally){
            Text(texto2
                ,
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                )
            )
            Icon(
                imageVector = imagen2
                , contentDescription = "foodtruck",
                tint = Color.Green,
                modifier = Modifier.size(40.dp)
            ) }
        }

    }
}


