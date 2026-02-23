package com.example.playlandmanagermobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class WorkerDashboardActivity : AppCompatActivity() {

    private val workerGamesFragment = WorkerGamesFragment()
    private val workerConfectioneryFragment = WorkerConfectioneryFragment()
    private val workerReservationsFragment = WorkerReservationsFragment()
    private val workerMaintenanceFragment = WorkerMaintenanceFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_dashboard)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_worker)
        replaceFragment(workerGamesFragment) // Load default fragment

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_worker_games -> replaceFragment(workerGamesFragment)
                R.id.nav_worker_confectionery -> replaceFragment(workerConfectioneryFragment)
                R.id.nav_worker_reservations -> replaceFragment(workerReservationsFragment)
                R.id.nav_worker_maintenance -> replaceFragment(workerMaintenanceFragment)
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container_worker, fragment)
            commit()
        }
    }
}