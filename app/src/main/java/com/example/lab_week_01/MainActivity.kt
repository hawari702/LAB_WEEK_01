package com.example.lab_week_01

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Binding UI elements
        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameInput = findViewById<TextInputEditText>(R.id.name_input)
        val studentNumberInput = findViewById<TextInputEditText>(R.id.student_number_input)
        val submitButton = findViewById<Button>(R.id.name_submit)

        // Set button click listener
        submitButton.setOnClickListener {
            val enteredName = nameInput.text.toString().trim()
            val studentNumber = studentNumberInput.text.toString().trim()

            when {
                enteredName.isEmpty() -> {
                    Toast.makeText(this, "Name field is empty!", Toast.LENGTH_SHORT).show()
                }
                studentNumber.isEmpty() -> {
                    Toast.makeText(this, "Student number field is empty!", Toast.LENGTH_SHORT).show()
                }
                studentNumber.length != 11 -> {
                    Toast.makeText(this, "Student number has to be 11 digits long", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    nameDisplay.text = "My name is: $enteredName\nStudent number: $studentNumber"
                }
            }
        }
    }
}
