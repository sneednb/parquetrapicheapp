package com.example.parqueeltrapiche.ui.components

import android.media.MediaPlayer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.parqueeltrapiche.R // <-- 1. CORRECCIÓN: Importar la R de tu proyecto

// Renombrado para que sea más claro
@Composable
fun PlaySoundButton() {
    val context = LocalContext.current
    // Usamos 'remember' para crear la instancia de MediaPlayer solo una vez
    val mediaPlayer = remember {
        MediaPlayer.create(context, R.raw.sonidobuho)
    }

    Button(
        onClick = {
            if (mediaPlayer.isPlaying) {
                mediaPlayer.pause()
                mediaPlayer.seekTo(0) // Reinicia al principio
            } else {
                mediaPlayer.start()
            }
        }
    ) {
        // 2. CORRECCIÓN: Añadir contenido al botón
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Reproducir Sonido"
        )
        Text(text = " Sonido Búho")
    }

    // Nota: Para liberar los recursos ('release()'), se debe hacer cuando el Composable
    // abandona la pantalla. Esto se maneja mejor con efectos como 'DisposableEffect'.
    // Para un botón simple, 'remember' ya es una gran mejora.
}

@Preview
@Composable
fun PreviewPlaySoundButton() {
    PlaySoundButton()
}




