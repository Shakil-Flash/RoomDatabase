package com.flash.roomdatabase

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.flash.roomdatabase.databinding.ActivitySignUpScreenBinding

class SignUpScreen : AppCompatActivity() {
    private lateinit var binding: ActivitySignUpScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpScreenBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        binding.btnSignup.setOnClickListener {
            val name = binding.etName.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (name.isEmpty()) {
                binding.nameLayout.error = "Enter Name"
                return@setOnClickListener
            } else {
                binding.nameLayout.error = null

            }
            when {
                email.isEmpty() -> {
                    binding.emailLayout.error = "Enter Email"
                    return@setOnClickListener
                }

                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    binding.emailLayout.error = "Invalid Email"
                    return@setOnClickListener
                }

                else -> {
                    binding.emailLayout.error = null
                }
            }

            when{
                password.isEmpty()->
                {
                    binding.passwordLayout.error="Enter Password"
                    return@setOnClickListener
                }
                password.length < 6 -> {
                    binding.passwordLayout.error = "Password should be at least 6 characters"
                    return@setOnClickListener
                }
                else -> {
                    binding.passwordLayout.error = null
                }
            }


            startActivity(Intent(this, HomeActivity::class.java))

        }
        binding.login.setOnClickListener {
            startActivity(Intent(this, SignInScreen::class.java))
        }
    }
}