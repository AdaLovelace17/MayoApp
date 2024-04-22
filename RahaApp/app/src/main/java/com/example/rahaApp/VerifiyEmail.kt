package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.rahaApp.databinding.ActivityVerifiyEmailBinding
import com.google.firebase.auth.FirebaseAuth

class VerifiyEmail : AppCompatActivity() {
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var binding: ActivityVerifiyEmailBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verifiy_email)
        binding= ActivityVerifiyEmailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth= FirebaseAuth.getInstance()
        binding.verified.setOnClickListener{
            firebaseAuth.currentUser?.reload()?.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = firebaseAuth.currentUser
                    if (user != null && user.isEmailVerified) {
                        startActivity(Intent(this,HomeActivity::class.java))
                    } else {
                        Toast.makeText(this, "you have to verify your email", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    // Failed to reload user data
                }
            }}
    }

}