package com.example.nammamistri

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.nammamistri.databinding.ActivityMainBinding
import com.example.nammamistri.ui.calculator.CalculatorFragment
import com.example.nammamistri.ui.rates.RatesFragment
import com.example.nammamistri.ui.sites.SitesFragment
import com.example.nammamistri.ui.team.TeamFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        loadFragment(CalculatorFragment())

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_calculator -> loadFragment(CalculatorFragment())
                R.id.nav_team -> loadFragment(TeamFragment())
                R.id.nav_sites -> loadFragment(SitesFragment())
                R.id.nav_rates -> loadFragment(RatesFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}