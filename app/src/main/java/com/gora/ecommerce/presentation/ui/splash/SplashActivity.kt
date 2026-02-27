package com.gora.ecommerce.presentation.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.gora.ecommerce.MainActivity
import com.gora.ecommerce.data.auth.AuthRepository
import com.gora.ecommerce.data.prefs.PreferencesRepository
import com.gora.ecommerce.presentation.ui.onboarding.OnboardingActivity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.components.SingletonComponent

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    private val viewModel: SplashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        observeNavigation()
        viewModel.decideNavigation()
    }

    private fun observeNavigation() {

        viewModel.navigation.observe(this){ destination ->

            when(destination){
                SplashNavigation.Auth -> startActivity(Intent(this, MainActivity::class.java))
                SplashNavigation.Main -> startActivity(Intent(this, MainActivity::class.java))
                SplashNavigation.Onboarding -> startActivity(Intent(this, OnboardingActivity::class.java))
            }
            finish()
        }
    }
}
