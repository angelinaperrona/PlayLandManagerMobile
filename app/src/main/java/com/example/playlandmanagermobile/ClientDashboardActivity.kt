package com.example.playlandmanagermobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class ClientDashboardActivity : AppCompatActivity() {

    private val ticketsFragment = TicketsFragment()
    private val confectioneryFragment = ConfectioneryFragment()
    private val profileFragment = ProfileFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_client_dashboard)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        replaceFragment(ticketsFragment) // Load default fragment

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tickets -> replaceFragment(ticketsFragment)
                R.id.nav_confectionery -> replaceFragment(confectioneryFragment)
                R.id.nav_profile -> replaceFragment(profileFragment)
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, fragment)
            commit()
        }
    }
}