package com.flash.roomdatabase

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.flash.roomdatabase.databinding.ActivitySignInScreenBinding

class SignInScreen : AppCompatActivity() {
    private lateinit var binding: ActivitySignInScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignInScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnSignIn.setOnClickListener {


            val inputemail = binding.etEmail.text.toString()
            val inputpassword = binding.etPassword.text.toString()

            when {
                inputemail.isEmpty() -> {
                    binding.emailLayout.error = "Enter Email"
                    return@setOnClickListener

                }

                !Patterns.EMAIL_ADDRESS.matcher(inputemail).matches() -> {

                    binding.emailLayout.error = "Invalid Email"
                    return@setOnClickListener
                }

                else -> {
                    binding.emailLayout.error = null
                }


            }

            when {

                inputpassword.isEmpty() -> {
                    binding.passwordLayout.error = "Enter password"
                    return@setOnClickListener
                }

                inputpassword.length < 6 -> {
                    binding.passwordLayout.error = "Password should be at least 6 characters"
                    return@setOnClickListener
                }


                else -> {
                    binding.passwordLayout.error = null
                }
            }
            startActivity(Intent(this, HomeActivity::class.java))
        }
        binding.tvSignup.setOnClickListener {
            startActivity(Intent(this, SignUpScreen::class.java))
        }


    }
}