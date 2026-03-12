package com.example.event_registration_app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val name = intent.getStringExtra("name") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val eventType = intent.getStringExtra("eventType") ?: ""
        val date = intent.getStringExtra("date") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val imageUriString = intent.getStringExtra("imageUri")

        findViewById<TextView>(R.id.tvConfirmName).text = "Full Name: $name"
        findViewById<TextView>(R.id.tvConfirmPhone).text = "Phone: $phone"
        findViewById<TextView>(R.id.tvConfirmEmail).text = "Email: $email"
        findViewById<TextView>(R.id.tvConfirmEventType).text = "Event Type: $eventType"
        findViewById<TextView>(R.id.tvConfirmDate).text = "Event Date: $date"
        findViewById<TextView>(R.id.tvConfirmGender).text = "Gender: $gender"

        if (imageUriString != null) {
            val ivConfirmProfile = findViewById<ImageView>(R.id.ivConfirmProfile)
            ivConfirmProfile.setImageURI(Uri.parse(imageUriString))
        }

        findViewById<Button>(R.id.btnBackHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}
