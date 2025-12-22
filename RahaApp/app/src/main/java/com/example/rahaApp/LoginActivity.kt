package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.example.rahaApp.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var authStateListener: FirebaseAuth.AuthStateListener
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        binding=ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth=FirebaseAuth.getInstance()
        authStateListener = FirebaseAuth.AuthStateListener { auth ->
            val user = auth.currentUser
            if (user != null) {
                // User is signed in
                // You can handle token refresh or other actions here if needed
            } else {
                // User is signed out
            }
        }
        binding.loginButton.setOnClickListener{
            val email=binding.email.text.toString()
            val password=binding.password.text.toString()

            if( email.isNotEmpty() && password.isNotEmpty() ){

                firebaseAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener{
                        if(it.isSuccessful){
                            val goHome= Intent(this,HomeActivity::class.java)
                            startActivity(goHome)
                        }else{
                            Toast.makeText( this,"incorrect password or email try again", Toast.LENGTH_SHORT).show()
                        }
                    }
            }else{
                Toast.makeText( this,"empty fields are not allowed !! ", Toast.LENGTH_SHORT).show()
            }
        }
        val SignInWithPhone=findViewById<LinearLayout>(R.id.phoneNumbSignIn)
        SignInWithPhone.setOnClickListener{
            val intent =Intent(this,LoginWithPhone::class.java)
            startActivity(intent)
        }
    }
}