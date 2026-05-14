package com.example.a77urs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class FormActivity : AppCompatActivity() {

    private lateinit var nameEdit: EditText
    private lateinit var phoneEdit: EditText
    private lateinit var villageEdit: EditText
    private lateinit var submitBtn: Button
    private lateinit var btnMapPick: Button

    // Receiver for the location selected in MapActivity
    private val getResult = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val name = result.data?.getStringExtra("name")
            villageEdit.setText(name)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        nameEdit = findViewById(R.id.nameEdit)
        phoneEdit = findViewById(R.id.phoneEdit)
        villageEdit = findViewById(R.id.villageEdit)
        submitBtn = findViewById(R.id.submitBtn)
        btnMapPick = findViewById(R.id.btnMapPick)

        btnMapPick.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            getResult.launch(intent)
        }

        submitBtn.setOnClickListener {
            val name = nameEdit.text.toString()
            if (name.isNotEmpty()) {
                Toast.makeText(this, "Thank you, $name! We will contact you soon.", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
            }
        }
    }
}