package com.example.furfriends

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class RegistrationActivity : AppCompatActivity() {

    // Firebase Database Reference
    private lateinit var databaseReference: DatabaseReference

    // UI Elements
    private lateinit var etUserId: EditText
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etAddress: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var btnRead: Button
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button
    private lateinit var tvUserData: TextView
    private lateinit var tvBackToLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize Firebase Database
        databaseReference = FirebaseDatabase.getInstance().getReference("Users")

        // Initialize UI Elements
        initializeViews()

        // Set up button listeners
        setupListeners()
    }

    private fun initializeViews() {
        etUserId = findViewById(R.id.et_user_id)
        etName = findViewById(R.id.et_name)
        etEmail = findViewById(R.id.et_email)
        etPhone = findViewById(R.id.et_phone)
        etAddress = findViewById(R.id.et_address)
        etPassword = findViewById(R.id.et_password)
        etConfirmPassword = findViewById(R.id.et_confirm_password)
        btnRegister = findViewById(R.id.btn_register)
        btnRead = findViewById(R.id.btn_read)
        btnUpdate = findViewById(R.id.btn_update)
        btnDelete = findViewById(R.id.btn_delete)
        tvUserData = findViewById(R.id.tv_user_data)
        tvBackToLogin = findViewById(R.id.tv_back_to_login)
    }

    private fun setupListeners() {
        // Create User
        btnRegister.setOnClickListener {
            createUser()
        }

        // Read User
        btnRead.setOnClickListener {
            readUser()
        }

        // Update User
        btnUpdate.setOnClickListener {
            updateUser()
        }

        // Delete User
        btnDelete.setOnClickListener {
            deleteUser()
        }

        // Back to Login
        tvBackToLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }

    // CREATE Operation
    private fun createUser() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val address = etAddress.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        // Validation
        if (name.isEmpty()) {
            etName.error = "Name is required"
            etName.requestFocus()
            return
        }

        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return
        }

        if (phone.isEmpty()) {
            etPhone.error = "Phone is required"
            etPhone.requestFocus()
            return
        }

        if (address.isEmpty()) {
            etAddress.error = "Address is required"
            etAddress.requestFocus()
            return
        }

        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return
        }

        if (confirmPassword.isEmpty()) {
            etConfirmPassword.error = "Please confirm password"
            etConfirmPassword.requestFocus()
            return
        }

        if (password != confirmPassword) {
            etConfirmPassword.error = "Passwords do not match"
            etConfirmPassword.requestFocus()
            return
        }

        // Generate unique user ID
        val userId = databaseReference.push().key ?: return

        // Create User object
        val user = User(userId, name, email, phone, address, password)

        // Save to Firebase
        databaseReference.child(userId).setValue(user)
            .addOnSuccessListener {
                Toast.makeText(this, "User created successfully!\nUser ID: $userId", Toast.LENGTH_LONG).show()
                etUserId.setText(userId)
                clearFields()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to create user: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // READ Operation
    private fun readUser() {
        val userId = etUserId.text.toString().trim()

        if (userId.isEmpty()) {
            etUserId.error = "User ID is required"
            etUserId.requestFocus()
            return
        }

        databaseReference.child(userId).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val user = snapshot.getValue(User::class.java)
                    if (user != null) {
                        // Display data in EditTexts
                        etName.setText(user.name)
                        etEmail.setText(user.email)
                        etPhone.setText(user.phone)
                        etAddress.setText(user.address)
                        etPassword.setText(user.password)
                        etConfirmPassword.setText(user.password)

                        // Display data in TextView
                        val userData = """
                            User ID: ${user.userId}
                            Name: ${user.name}
                            Email: ${user.email}
                            Phone: ${user.phone}
                            Address: ${user.address}
                        """.trimIndent()
                        tvUserData.text = userData

                        Toast.makeText(this@RegistrationActivity, "User data loaded successfully", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@RegistrationActivity, "User not found", Toast.LENGTH_SHORT).show()
                    tvUserData.text = "No data to display"
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@RegistrationActivity, "Failed to read data: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    // UPDATE Operation
    private fun updateUser() {
        val userId = etUserId.text.toString().trim()
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val address = etAddress.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (userId.isEmpty()) {
            etUserId.error = "User ID is required"
            etUserId.requestFocus()
            return
        }

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "All fields are required for update", Toast.LENGTH_SHORT).show()
            return
        }

        // Create updated user object
        val updatedUser = User(userId, name, email, phone, address, password)

        // Update in Firebase
        databaseReference.child(userId).setValue(updatedUser)
            .addOnSuccessListener {
                Toast.makeText(this, "User updated successfully", Toast.LENGTH_SHORT).show()

                // Refresh display
                val userData = """
                    User ID: ${updatedUser.userId}
                    Name: ${updatedUser.name}
                    Email: ${updatedUser.email}
                    Phone: ${updatedUser.phone}
                    Address: ${updatedUser.address}
                """.trimIndent()
                tvUserData.text = userData
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to update user: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // DELETE Operation
    private fun deleteUser() {
        val userId = etUserId.text.toString().trim()

        if (userId.isEmpty()) {
            etUserId.error = "User ID is required"
            etUserId.requestFocus()
            return
        }

        // Delete from Firebase
        databaseReference.child(userId).removeValue()
            .addOnSuccessListener {
                Toast.makeText(this, "User deleted successfully", Toast.LENGTH_SHORT).show()
                clearFields()
                tvUserData.text = "No data to display"
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to delete user: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // Helper function to clear input fields
    private fun clearFields() {
        etName.text.clear()
        etEmail.text.clear()
        etPhone.text.clear()
        etAddress.text.clear()
        etPassword.text.clear()
        etConfirmPassword.text.clear()
    }
}