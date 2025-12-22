package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.Toast
import com.example.rahaApp.databinding.ActivityLoginWithPhoneBinding
import com.example.rahaApp.phoneSaveCofirmation.UserPreferences
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthProvider

class LoginWithPhone : AppCompatActivity() {
    private lateinit var firebaseAuth : FirebaseAuth
    private lateinit var binding: ActivityLoginWithPhoneBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_with_phone)
        binding = ActivityLoginWithPhoneBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth=FirebaseAuth.getInstance()
        binding.login.setOnClickListener {
            val phone = binding.pho.text.toString()
            val password = binding.pass.text.toString()

            if(phone.isNotEmpty() && password.isNotEmpty()){ // Check both phone and password
                if (UserPreferences.isPhoneConfirmed(this)) {
                    signInWithPhoneNumberAndPassword(phone+"@raha.com", password)
                }else{
                    Toast.makeText(this@LoginWithPhone, "your phone number is not confirmed try with your email!!", Toast.LENGTH_SHORT).show()
                }

        val emailSignIn=findViewById<LinearLayout>(R.id.emailSignIn)
        emailSignIn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
                binding.SignUpAct.setOnClickListener{
                    startActivity(Intent(this,SignupActivity::class.java))
                }
    }
        }
    }

    private fun signInWithPhoneNumberAndPassword(phoneNumber: String, password: String) {
        // Authenticate with phone number and password
        firebaseAuth.signInWithEmailAndPassword(phoneNumber, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, navigate to the next activity or perform desired action
                    Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
                    // Example: navigate to the main activity
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                } else {
                    // Sign in failed, display a message to the user.
                    Toast.makeText(this, "Login failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}