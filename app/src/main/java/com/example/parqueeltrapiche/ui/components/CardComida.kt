package com.example.parqueeltrapiche.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parqueeltrapiche.data.Ave
import com.example.parqueeltrapiche.data.Comida

@Composable
fun ComidaItem(comida: Comida, onClick: () -> Unit) {
    Spacer(modifier = Modifier.height(20.dp))
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha =0.55f )
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ){
        Column {
            Image(
                painter = painterResource(comida.imagen),
                contentDescription = comida.descripcion,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )


            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = comida.nombre,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )


                Spacer(modifier = Modifier.height(8.dp))


                Text(
                    text = comida.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                        fontSize = 18.sp,
                        color = Color.Black

                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

}