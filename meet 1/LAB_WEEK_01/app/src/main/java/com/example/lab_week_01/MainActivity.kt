package com.example.lab_week_01

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameDisplay: TextView = findViewById(R.id.name_display)
        val submitBtn: Button = findViewById(R.id.name_submit)

        submitBtn.setOnClickListener {
            val name = findViewById<TextInputEditText>(R.id.name_input)
                .text?.toString()?.trim().orEmpty()
            val student = findViewById<TextInputEditText>(R.id.student_input)
                .text?.toString()?.trim().orEmpty()

            // 1) Empty name?
            if (name.isEmpty()) {
                toastCenter(getString(R.string.name_empty))
                return@setOnClickListener
            }

            // 2) Student number must be exactly 11 digits
            val validStudent = student.matches(Regex("^\\d{11}$"))
            if (!validStudent) {
                toastCenter(getString(R.string.student_invalid))
                return@setOnClickListener
            }

            // 3) Update the display text
            nameDisplay.text = "${getString(R.string.name_greet)} $name\n" +
                    "${getString(R.string.student_greet)} $student"
        }
    }

    private fun toastCenter(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).apply {
            setGravity(Gravity.CENTER, 0, 0)
            show()
        }
    }
}