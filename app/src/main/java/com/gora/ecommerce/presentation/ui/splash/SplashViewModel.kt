package com.gora.ecommerce.presentation.ui.splash

import android.app.Application
import androidx.appcompat.app.AppCompatActivity.MODE_PRIVATE
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.gora.ecommerce.data.auth.AuthRepository
import com.gora.ecommerce.data.prefs.PreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val preferencesRepository: PreferencesRepository): ViewModel() {

    private val _navigation = MutableLiveData<SplashNavigation>()
    val navigation: LiveData<SplashNavigation> = _navigation

    fun decideNavigation(){
        _navigation.value = when{
            preferencesRepository.isFirstLaunch() -> SplashNavigation.Onboarding
            authRepository.isLoggedIn() -> SplashNavigation.Main
            else -> SplashNavigation.Auth
        }

    }
}