package com.example.panvalidation

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPan = findViewById<EditText>(R.id.et_pan)
        val etPincode = findViewById<EditText>(R.id.et_pincode)
        val btnValidate = findViewById<Button>(R.id.btn_validate)

        btnValidate.setOnClickListener {

            val pan = etPan.text.toString().trim()
            val pincode = etPincode.text.toString().trim()

            // i) Not empty check
            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Both fields should not be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) PAN validation (10 alphanumeric characters)
            val panPattern = Regex("^[A-Za-z0-9]{10}$")

            if (!panPattern.matches(pan)) {
                Toast.makeText(this, "PAN must be 10 alphanumeric characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // iii) Pincode validation (exactly 6 digits)
            val pincodePattern = Regex("^[0-9]{6}$")

            if (!pincodePattern.matches(pincode)) {
                Toast.makeText(this, "Pincode must be exactly 6 digits", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}