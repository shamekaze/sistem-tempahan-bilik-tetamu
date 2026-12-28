package com.sam.mobileuiapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import okhttp3.*
import okhttp3.FormBody
import org.json.JSONObject
import java.io.IOException

class LoginActivity : AppCompatActivity() {

    private val client = OkHttpClient()
    private val apiUrl = "http://10.0.2.2/hotel-app/hbms/api.php"
    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        session = SessionManager(this)

        // If user is already logged in, redirect to HomeActivity directly
        if (session.isLoggedIn()) {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)http://10.0.2.2/hotel-app/hbms/api.php
            finish()
            return
        }

        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // Login button click action
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Sila masukkan email dan kata laluan", Toast.LENGTH_SHORT).show()
            } else {
                performLogin(email, password)
            }
        }

        // Reset button action
        btnReset.setOnClickListener {
            etEmail.setText("")
            etPassword.setText("")
            Toast.makeText(this, "Form dikosongkan", Toast.LENGTH_SHORT).show()
        }

        // Navigate to Register screen
        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // Forgot password placeholder action
        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Sila rujuk laman web untuk penetapan semula kata laluan", Toast.LENGTH_SHORT).show()
        }
    }

    private fun performLogin(email: String, pass: String) {
        val formBody = FormBody.Builder()
            .add("action", "login")
            .add("email", email)
            .add("password", pass)
            .build()

        val request = Request.Builder()
            .url(apiUrl)
            .post(formBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(this@LoginActivity, "Ralat sambungan: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val responseData = response.body?.string()
                if (responseData != null) {
                    try {
                        val json = JSONObject(responseData)
                        val status = json.getString("status")
                        val message = json.getString("message")

                        runOnUiThread {
                            if (status == "success") {
                                Toast.makeText(this@LoginActivity, message, Toast.LENGTH_SHORT).show()
                                val userObj = json.getJSONObject("user")
                                
                                val userId = userObj.getString("ID")
                                val fullName = userObj.getString("FullName")
                                val mobile = userObj.getString("MobileNumber")
                                val userEmail = userObj.getString("Email")
                                val regDate = userObj.getString("RegDate")

                                // Save user data to Shared Preferences session
                                session.saveSession(userId, fullName, userEmail, mobile, regDate)

                                val intent = Intent(this@LoginActivity, HomeActivity::class.java)
                                startActivity(intent)
                                finish()
                            } else {
                                Toast.makeText(this@LoginActivity, message, Toast.LENGTH_LONG).show()
                            }
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            Toast.makeText(this@LoginActivity, "Ralat parsing data: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        })
    }
}