package com.example.parqueeltrapiche.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp


@Composable
fun BotonMapa(){
    val context = LocalContext.current
    val gmmlntenUri = Uri.parse("google.navigation:q=Parque+el+Trapiche")
    val mapIntent = Intent(Intent.ACTION_VIEW, gmmlntenUri).apply{
        setPackage("com.google.android.apps.maps")
    }
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            if(mapIntent.resolveActivity(context.packageManager) != null){
                context.startActivity(mapIntent)
            } else {
                val fallback = Intent(Intent.ACTION_VIEW, gmmlntenUri)
                if(
                    fallback.resolveActivity(context.packageManager) != null
                ){
                    context.startActivity(fallback)
                    }
                }
            }
    )
            {
        Text(text = "Ver Mapa")
    }
}
