package com.example.controlefas
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
class MainActivity : AppCompatActivity() {
   override fun onCreate(savedInstanceState: Bundle?) {
       super.onCreate(savedInstanceState)
       val tv = TextView(this)
       tv.text = "Bienvenue dans l'application de contrôle FAS"
       setContentView(tv)
   }
}
