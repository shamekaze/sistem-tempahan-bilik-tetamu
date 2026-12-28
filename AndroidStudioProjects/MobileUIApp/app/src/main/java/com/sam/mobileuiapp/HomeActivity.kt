package com.sam.mobileuiapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Find views from activity_home.xml
        val btnNotification = findViewById<TextView>(R.id.btnNotification)
        val btnDeluxeRoom = findViewById<LinearLayout>(R.id.btnDeluxeRoom)
        val btnStandardRoom = findViewById<LinearLayout>(R.id.btnStandardRoom)
        val btnSuiteRoom = findViewById<LinearLayout>(R.id.btnSuiteRoom)
        val btnFamilyRoom = findViewById<LinearLayout>(R.id.btnFamilyRoom)
        val navProfile = findViewById<LinearLayout>(R.id.navProfile)

        // Room selection action
        btnDeluxeRoom.setOnClickListener {
            Toast.makeText(this, "Membuka tempahan Deluxe Room...", Toast.LENGTH_SHORT).show()
        }

        btnStandardRoom.setOnClickListener {
            Toast.makeText(this, "Membuka tempahan Standard Room...", Toast.LENGTH_SHORT).show()
        }

        btnSuiteRoom.setOnClickListener {
            Toast.makeText(this, "Membuka tempahan Suite Room...", Toast.LENGTH_SHORT).show()
        }

        btnFamilyRoom.setOnClickListener {
            Toast.makeText(this, "Membuka tempahan Family Room...", Toast.LENGTH_SHORT).show()
        }

        btnNotification.setOnClickListener {
            Toast.makeText(this, "Tiada notifikasi baharu", Toast.LENGTH_SHORT).show()
        }

        // Navigation to Profile Screen from Bottom Bar
        navProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}