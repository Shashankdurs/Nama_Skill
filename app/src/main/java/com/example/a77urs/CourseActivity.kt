package com.example.a77urs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CourseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_courses)

        // List of all Course Button IDs
        val buttonIds = listOf(
            R.id.btnCourse1, R.id.btnCourse2, R.id.btnCourse3, R.id.btnCourse4,
            R.id.btnCourse5, R.id.btnCourse6, R.id.btnCourse7, R.id.btnCourse8
        )

        // Set click listeners for all to open FormActivity
        for (id in buttonIds) {
            findViewById<Button>(id).setOnClickListener {
                startActivity(Intent(this, FormActivity::class.java))
            }
        }
    }
}