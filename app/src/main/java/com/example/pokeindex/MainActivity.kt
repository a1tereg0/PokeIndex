package com.example.pokeindex

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val mainBtn = findViewById<Button>(R.id.main_button)
        val resultText = findViewById<TextView>(R.id.result_text)

        mainBtn.setOnClickListener {
            lifecycleScope.launch {
                resultText.text = "Loading..."
                mainBtn.isEnabled = false
                val apiService = (application as PokeIndexApplication).serviceLocator.apiService
                val result = try {
                    apiService.getPokemons()
                } catch (e: HttpException) {
                    null
                } catch (e: IOException){
                    null
                } catch (e: Exception) {
                    null
                }
                mainBtn.isEnabled = true
                resultText.text = result?.toString()
            }
        }
    }
    private suspend fun sleep() {
        withContext(Dispatchers.IO) {
            Thread.sleep(2000)
        }
    }
}