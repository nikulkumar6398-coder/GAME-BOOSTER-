package com.example.booster

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.boost_button)
        button.setOnClickListener {
            if (BoostManager.hasShizukuPermission()) {

                BoostManager.stopBackgroundApps(this)

                Toast.makeText(this, "Game Booster Activated!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Grant Shizuku permission first", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
