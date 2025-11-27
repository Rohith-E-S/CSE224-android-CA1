package com.example.ca1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val button = findViewById<Button>(R.id.button)
        val name = findViewById<EditText>(R.id.name)
        val regno = findViewById<EditText>(R.id.regno)
        val totalclasses = findViewById<EditText>(R.id.totalclasses)
        val attendedclasses = findViewById<EditText>(R.id.attendedclasses)
        val resultTextView = findViewById<TextView>(R.id.resultTextView)

        button.setOnClickListener {
            val name1 = name.text.toString()
            val regno1 = regno.text.toString()
            val totalclasses1 = totalclasses.text.toString().toDoubleOrNull()
            val attendedclasses1 = attendedclasses.text.toString().toDoubleOrNull()

            if (totalclasses1 != null && attendedclasses1 != null) {
                if (totalclasses1 > 0) {
                    val attendancePercentage = attendedclasses1 / totalclasses1
                    if (attendancePercentage > 0.75) {
                        resultTextView.text = "$name1 with registration number $regno1 is Eligible"
                    } else {
                        resultTextView.text = " $name1 with registration number $regno1 is Not Eligible"
                    }
                } else {
                    resultTextView.text = "Total classes must be greater than zero."
                }
            } else {
                resultTextView.text = "Please enter valid numbers for total and attended classes."
            }
        }
    }
}