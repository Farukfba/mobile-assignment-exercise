package com.example.myapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.myapplication.CalculatorFragment
import com.example.myapplication.FormFragment
import com.example.myapplication.ProductFragment
import com.example.myapplication.ProfileFragment
import com.example.myapplication.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Load default fragment (FormFragment)
        loadFragment(FormFragment())

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_form -> loadFragment(FormFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
                R.id.nav_product -> loadFragment(ProductFragment())
                R.id.nav_calculator -> loadFragment(CalculatorFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
