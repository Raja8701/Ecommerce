package com.gora.ecommerce.presentation.ui.splash

sealed class SplashNavigation {
    object Onboarding: SplashNavigation()
    object Main: SplashNavigation()
    object Auth: SplashNavigation()
}