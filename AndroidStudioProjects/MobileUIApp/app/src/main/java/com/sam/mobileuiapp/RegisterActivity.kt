package com.sam.mobileuiapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import okhttp3.*
import org.json.JSONObject
import java.io.IOException

class RegisterActivity : AppCompatActivity() {

    private val client = OkHttpClient()
    private val apiUrl = "http://10.0.2.2/hotel-app/hbms/api.php"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. Initialize Views matching XML IDs
        val btnBack = findViewById<TextView>(R.id.btnBack)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etMobileNumber = findViewById<EditText>(R.id.etMobileNumber)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etRegisterEmail = findViewById<EditText>(R.id.etRegisterEmail)
        val etRegisterPassword = findViewById<EditText>(R.id.etRegisterPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val cbTerms = findViewById<CheckBox>(R.id.cbTerms)
        val btnRegisterReset = findViewById<Button>(R.id.btnRegisterReset)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvBackToLogin = findViewById<TextView>(R.id.tvBackToLogin)

        // 2. Header Back Arrow Action
        btnBack.setOnClickListener {
            Toast.makeText(this, "Kembali ke skrin terdahulu", Toast.LENGTH_SHORT).show()
            finish()
        }

        // 3. Reset Button Action (Clears all fields and errors)
        btnRegisterReset.setOnClickListener {
            etFullName.setText("")
            etMobileNumber.setText("")
            etAddress.setText("")
            etRegisterEmail.setText("")
            etRegisterPassword.setText("")
            etConfirmPassword.setText("")
            cbTerms.isChecked = false

            // Clear inline error popups
            etFullName.error = null
            etMobileNumber.error = null
            etAddress.error = null
            etRegisterEmail.error = null
            etRegisterPassword.error = null
            etConfirmPassword.error = null

            Toast.makeText(this, "RESET BERJAYA: Semua borang telah dikosongkan!", Toast.LENGTH_SHORT).show()
        }

        // 4. Sign Up Button Action with Inline Validation
        btnRegister.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val phone = etMobileNumber.text.toString().trim()
            val address = etAddress.text.toString().trim()
            val email = etRegisterEmail.text.toString().trim()
            val pass = etRegisterPassword.text.toString().trim()
            val confirmPass = etConfirmPassword.text.toString().trim()
            val isChecked = cbTerms.isChecked

            when {
                name.isEmpty() -> {
                    etFullName.error = "Sila isi nama penuh"
                    etFullName.requestFocus()
                }
                phone.isEmpty() -> {
                    etMobileNumber.error = "Sila isi nombor telefon"
                    etMobileNumber.requestFocus()
                }
                address.isEmpty() -> {
                    etAddress.error = "Sila isi alamat"
                    etAddress.requestFocus()
                }
                email.isEmpty() -> {
                    etRegisterEmail.error = "Sila isi e-mel"
                    etRegisterEmail.requestFocus()
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    etRegisterEmail.error = "Format e-mel tidak sah"
                    etRegisterEmail.requestFocus()
                }
                pass.isEmpty() -> {
                    etRegisterPassword.error = "Sila isi kata laluan"
                    etRegisterPassword.requestFocus()
                }
                pass.length < 6 -> {
                    etRegisterPassword.error = "Kata laluan mestilah sekurang-kurangnya 6 aksara"
                    etRegisterPassword.requestFocus()
                }
                confirmPass.isEmpty() -> {
                    etConfirmPassword.error = "Sila sahkan kata laluan"
                    etConfirmPassword.requestFocus()
                }
                pass != confirmPass -> {
                    etConfirmPassword.error = "Kata laluan tidak sepadan"
                    etConfirmPassword.requestFocus()
                }
                !isChecked -> {
                    Toast.makeText(this, "Sila persetujui terma dan syarat terlebih dahulu", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    performRegister(name, phone, email, pass)
                }
            }
        }

        // 5. LOGIN Redirection Action
        tvBackToLogin.setOnClickListener {
            Toast.makeText(this, "Navigasi ke Skrin Login", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun performRegister(name: String, phone: String, email: String, pass: String) {
        val formBody = FormBody.Builder()
            .add("action", "register")
            .add("fname", name)
            .add("mobno", phone)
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
                    Toast.makeText(this@RegisterActivity, "Ralat sambungan: ${e.message}", Toast.LENGTH_LONG).show()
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
                                Toast.makeText(this@RegisterActivity, message, Toast.LENGTH_LONG).show()
                                finish() // Go back to login screen on success
                            } else {
                                Toast.makeText(this@RegisterActivity, message, Toast.LENGTH_LONG).show()
                            }
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            Toast.makeText(this@RegisterActivity, "Ralat parsing data: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        })
    }
}