package com.example.event_registration_app

import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class EventRegistrationActivity : AppCompatActivity() {

    private var selectedDate = ""
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            val ivProfile = findViewById<ImageView>(R.id.ivProfile)
            ivProfile.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_registration)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spinnerEventType = findViewById<Spinner>(R.id.spinnerEventType)
        val btnPickDate = findViewById<Button>(R.id.btnPickDate)
        val tvSelectedDate = findViewById<TextView>(R.id.tvSelectedDate)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val btnChooseImage = findViewById<Button>(R.id.btnChooseImage)
        val cbTerms = findViewById<CheckBox>(R.id.cbTerms)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnPickDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, { _, y, m, d ->
                selectedDate = "$d/${m + 1}/$y"
                tvSelectedDate.text = "Selected Date: $selectedDate"
            }, year, month, day).show()
        }

        btnChooseImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val eventType = spinnerEventType.selectedItemPosition
            val genderId = rgGender.checkedRadioButtonId

            // Validation
            if (name.isEmpty()) {
                etName.error = "Full name is required"
                return@setOnClickListener
            }
            if (phone.isEmpty()) {
                etPhone.error = "Phone number is required"
                return@setOnClickListener
            }
            if (phone.length < 10) {
                etPhone.error = "Enter a valid phone number"
                return@setOnClickListener
            }
            if (email.isEmpty()) {
                etEmail.error = "Email is required"
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Enter a valid email address"
                return@setOnClickListener
            }
            if (eventType == 0) {
                Toast.makeText(this, "Please select an event type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Please select an event date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (genderId == -1) {
                Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!cbTerms.isChecked) {
                Toast.makeText(this, "Please accept the Terms and Conditions", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedGender = findViewById<RadioButton>(genderId).text.toString()
            val selectedEventType = spinnerEventType.selectedItem.toString()

            // Alert Dialog confirmation
            AlertDialog.Builder(this)
                .setTitle("Confirm Registration")
                .setMessage("Are you sure you want to submit your registration?")
                .setPositiveButton("Yes") { _, _ ->
                    val intent = Intent(this, ConfirmationActivity::class.java)
                    intent.putExtra("name", name)
                    intent.putExtra("phone", phone)
                    intent.putExtra("email", email)
                    intent.putExtra("eventType", selectedEventType)
                    intent.putExtra("date", selectedDate)
                    intent.putExtra("gender", selectedGender)
                    if (selectedImageUri != null) {
                        intent.putExtra("imageUri", selectedImageUri.toString())
                    }
                    startActivity(intent)
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}
