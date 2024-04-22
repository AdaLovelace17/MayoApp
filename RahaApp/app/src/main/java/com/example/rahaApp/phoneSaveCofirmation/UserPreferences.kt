package com.example.rahaApp.phoneSaveCofirmation

import android.content.Context
import android.content.SharedPreferences

object UserPreferences {

    fun getSharedPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences("user_preferences", Context.MODE_PRIVATE)
    }

    fun isPhoneConfirmed(context: Context): Boolean {
        val sharedPref = getSharedPreferences(context)
        return sharedPref.getBoolean("phone_confirmed", false)
    }

    fun savePhoneConfirmation(context: Context, isConfirmed: Boolean) {
        val sharedPref = getSharedPreferences(context).edit()
        with(sharedPref) {
            putBoolean("phone_confirmed", isConfirmed)
            apply()
        }
    }
}