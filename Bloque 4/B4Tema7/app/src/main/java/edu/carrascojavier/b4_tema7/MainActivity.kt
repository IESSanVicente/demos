package edu.carrascojavier.b4_tema7

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import edu.carrascojavier.b4_tema7.screens.camara.PantallaCamara
import edu.carrascojavier.b4_tema7.utils.AlmacenPortadas
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaCamara(
                libroId = "/works/OL45804W",
                onFotoCapturada = {
                    lifecycleScope.launch {
                        val uri = AlmacenPortadas.copiarDesdeUri(this@MainActivity, it, "1")?.path
                        Log.d("MainActivity", "Foto copiada a: $uri")
                    }
                }
            )
        }
    }
}
