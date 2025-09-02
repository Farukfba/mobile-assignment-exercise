package com.example.myapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.myapplication.ConstraintLayoutFragment
import com.example.myapplication.GridLayoutFragment
import com.example.myapplication.LinearLayoutFragment
import com.example.myapplication.R
import com.example.myapplication.RelativeLayoutFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Set default fragment
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LinearLayoutFragment())
                .commit()
        }

        bottomNavigation.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_linear -> LinearLayoutFragment()
                R.id.nav_relative -> RelativeLayoutFragment()
                R.id.nav_constraint -> ConstraintLayoutFragment()
                R.id.nav_grid -> GridLayoutFragment()
                else -> LinearLayoutFragment()
            }

            supportFragmentManager.beginTransaction()
                .setCustomAnimations(
                    android.R.anim.fade_in,
                    android.R.anim.fade_out
                )
                .replace(R.id.fragment_container, fragment)
                .commit()

            true
        }
    }
}