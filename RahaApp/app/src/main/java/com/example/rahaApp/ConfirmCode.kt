package com.example.rahaApp

import android.content.ContentValues.TAG
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.rahaApp.RecyclerView1.PhoneAuthHelper
import com.example.rahaApp.databinding.ActivityConfirmCodeBinding
import com.example.rahaApp.databinding.ActivitySignupBinding
import com.example.rahaApp.phoneSaveCofirmation.UserPreferences
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthProvider

class ConfirmCode : AppCompatActivity() {
    lateinit var SignupActivity:SignupActivity
    lateinit var binding: ActivityConfirmCodeBinding
    lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityConfirmCodeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val storedVerificationId=intent.getStringExtra("Vid")
        val storedPone=intent.getStringExtra("phone")
        val storedEmail=intent.getStringExtra("email")
        val storedPassword=intent.getStringExtra("password")
        val storedUsername=intent.getStringExtra("username")
        val storedWilaya=intent.getStringExtra("wilaya")
        auth=FirebaseAuth.getInstance()
        val otpGiven=findViewById<EditText>(R.id.code)
        binding.buttonConfirm.setOnClickListener{
            var otp=otpGiven.text.toString().trim()
            if(!otp.isEmpty()){
                val credential = PhoneAuthProvider.getCredential(storedVerificationId.toString(), otp)
                signInWithPhoneAuthCredential(credential,storedUsername.toString(),storedEmail.toString()
                    ,storedPassword.toString(),storedPone.toString(),storedWilaya.toString())
            }else{
                Toast.makeText(this,"Enter OTP",Toast.LENGTH_SHORT).show()
            }
        }

    }
    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential,username:String,email:String,password:String,phone:String
      ,wilaya:String) {
        auth.signInWithCredential(credential).addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    auth.createUserWithEmailAndPassword(phone+"@raha.com",password).addOnSuccessListener {
                    startActivity(Intent(applicationContext,HomeActivity::class.java))
                        SignupActivity.AddMoreUserInfo(username,phone+"@raha.com",
                            email,wilaya,"01/01/2000",password,
                            "write your bio",0,"gs://rahaapplication.appspot.com/pr.png")
                        UserPreferences.savePhoneConfirmation(this@ConfirmCode,true)
                        finish()
                    }
                } else {
                    if (task.exception is FirebaseAuthInvalidCredentialsException) {
                        Toast.makeText(this,"Invalid OTP",Toast.LENGTH_SHORT).show()
                    }
                }
            }
    }
}