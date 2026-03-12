package com.example.loginpage

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val validateBtn = findViewById<Button>(R.id.btnValidate)

        validateBtn.setOnClickListener {

            val emailText = email.text.toString()
            val passwordText = password.text.toString()

            val emailPattern = Regex("^[a-zA-Z0-9._%+-]+@college\\.(edu|ac\\.in)$")
            val passwordPattern = Regex("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#\$%^&+=!]).{12,}$")

            if (emailText.isEmpty() || passwordText.isEmpty()) {
                Toast.makeText(this, "Fields should not be empty", Toast.LENGTH_SHORT).show()
            }
            else if (!emailText.matches(emailPattern)) {
                Toast.makeText(this, "Enter valid college email ID", Toast.LENGTH_SHORT).show()
            }
            else if (!passwordText.matches(passwordPattern)) {
                Toast.makeText(this, "Password must have 12 chars, 1 uppercase, 1 number & 1 special symbol", Toast.LENGTH_LONG).show()
            }
            else {
                Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

