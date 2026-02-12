package com.example.tareaequipo_profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.tareaequipo_profile.Componentes.Perfil
import com.example.tareaequipo_profile.ui.theme.TareaEquipo_ProfileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TareaEquipo_ProfileTheme {
                Perfil()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PerfilPreview() {
    TareaEquipo_ProfileTheme {
        Perfil()
    }
}