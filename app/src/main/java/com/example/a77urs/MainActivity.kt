package com.example.a77urs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var courseBtn: Button
    private lateinit var interestBtn: Button
    private lateinit var mapBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        courseBtn = findViewById(R.id.courseBtn)
        interestBtn = findViewById(R.id.interestBtn)
        mapBtn = findViewById(R.id.mapBtn)

        courseBtn.setOnClickListener {
            startActivity(Intent(this, CourseActivity::class.java))
        }

        interestBtn.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }

        mapBtn.setOnClickListener {
            startActivity(Intent(this, MapActivity::class.java))
        }
    }
}