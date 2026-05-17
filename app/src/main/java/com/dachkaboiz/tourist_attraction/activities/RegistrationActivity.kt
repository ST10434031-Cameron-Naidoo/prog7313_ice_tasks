package com.dachkaboiz.tourist_attraction.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.data.AppData
import com.dachkaboiz.tourist_attraction.models.User

class RegistrationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        val etName = findViewById<EditText>(R.id.etName)
        val etSurname = findViewById<EditText>(R.id.etSurname)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etCountry = findViewById<EditText>(R.id.etCountry)
        val etTravelInterest = findViewById<EditText>(R.id.etTravelInterest)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val surname = etSurname.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val country = etCountry.text.toString().trim()
            val travelInterest = etTravelInterest.text.toString().trim()

            // Validation: all fields are required
            if (name.isEmpty() || surname.isEmpty() || username.isEmpty() ||
                password.isEmpty() || country.isEmpty() || travelInterest.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check if username already exists
            if (AppData.users.any { it.username == username }) {
                Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save user and go to login
            val newUser = User(name, surname, username, password, country, travelInterest)
            AppData.users.add(newUser)
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}