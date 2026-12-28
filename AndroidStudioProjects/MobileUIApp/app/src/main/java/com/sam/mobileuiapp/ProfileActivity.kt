package com.sam.mobileuiapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Find views from activity_profile.xml
        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        val etProfileName = findViewById<EditText>(R.id.etProfileName)
        val etProfileMobile = findViewById<EditText>(R.id.etProfileMobile)
        val btnEditProfile = findViewById<Button>(R.id.btnEditProfile)
        val btnSettingsOption = findViewById<Button>(R.id.btnSettingsOption)
        val btnChangePassword = findViewById<Button>(R.id.btnChangePassword)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val navHome = findViewById<LinearLayout>(R.id.navHomeFromProfile)

        // Update profile details (simulates the update action from profile.php)
        btnEditProfile.setOnClickListener {
            val updatedName = etProfileName.text.toString().trim()
            val updatedMobile = etProfileMobile.text.toString().trim()

            if (updatedName.isEmpty() || updatedMobile.isEmpty()) {
                Toast.makeText(this, "Nama dan No. Telefon tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                tvUserName.text = updatedName
                Toast.makeText(this, "Profil berjaya dikemaskini!", Toast.LENGTH_SHORT).show()
            }
        }

        // Settings option placeholder (hidden but bound to avoid NullPointerException if referenced)
        btnSettingsOption.setOnClickListener {
            Toast.makeText(this, "Tetapan dibuka", Toast.LENGTH_SHORT).show()
        }

        btnChangePassword.setOnClickListener {
            Toast.makeText(this, "Halaman Tukar Kata Laluan dibuka", Toast.LENGTH_SHORT).show()
        }

        // Logout action: Returns user to Login screen and clears session stack
        btnLogout.setOnClickListener {
            Toast.makeText(this, "Log keluar berjaya", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Bottom Navigation back to Home Screen
        navHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}