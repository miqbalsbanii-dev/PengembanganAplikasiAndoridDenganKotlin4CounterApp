package com.example.pemrogramanmobile1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pemrogramanmobile1.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvCounter.text = "0"

        binding.btnDisplayMessage.setOnClickListener {

            Toast.makeText(
                applicationContext,
                "Hello World",
                Toast.LENGTH_LONG
            ).show()

            val intent = Intent(
                this@MainActivity,
                SecondActivity::class.java
            )

            startActivity(intent)
        }

        binding.btnDisplayMessage.setOnLongClickListener {

            Snackbar.make(
                binding.rootLayout,
                "Long Click",
                Snackbar.LENGTH_LONG
            ).show()

            true
        }
    }

    fun addNumber(v: View) {
        val currVal = binding.tvCounter.text.toString().toInt()
        binding.tvCounter.text = (currVal + 1).toString()
    }

    fun subtractNumber(v: View) {
        val currVal = binding.tvCounter.text.toString().toInt()
        binding.tvCounter.text = (currVal - 1).toString()
    }

    fun resetNumber(v: View) {
        binding.tvCounter.text = "0"
    }
}