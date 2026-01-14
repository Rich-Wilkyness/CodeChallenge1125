package com.tc.mylibrary

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.tc.mylibrary.databinding.ActivityMainBinding
import com.tc.mylibrary.ui.BooksViewModel


class MainActivity : AppCompatActivity() {

    private val booksViewModel: BooksViewModel by viewModels()

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onDestroy() {
        super.onDestroy()
//        binding = null
    }
}

