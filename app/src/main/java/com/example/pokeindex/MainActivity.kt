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
                sleep()
                mainBtn.isEnabled = true
                resultText.text = "Loaded"
            }
        }
    }
    private suspend fun sleep() {
        withContext(Dispatchers.IO) {
            Thread.sleep(2000)
        }
    }
}