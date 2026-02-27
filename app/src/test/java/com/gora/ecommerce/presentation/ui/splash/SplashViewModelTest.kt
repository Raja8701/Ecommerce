package com.gora.ecommerce.presentation.ui.splash

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.gora.ecommerce.data.auth.AuthRepository
import com.gora.ecommerce.data.prefs.PreferencesRepository
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever


@ExperimentalCoroutinesApi
class SplashViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var authRepository: AuthRepository
    private lateinit var preferencesRepository: PreferencesRepository
    private lateinit var splashViewModel: SplashViewModel


    @Before
    fun setup(){
        authRepository = mock()
        preferencesRepository = mock()
        splashViewModel = SplashViewModel(authRepository, preferencesRepository)
    }

    @Test
    fun `when first launch then navigate to onBoarding`(){
        whenever(preferencesRepository.isFirstLaunch()).thenReturn(true)

        splashViewModel.decideNavigation()

        assertEquals(SplashNavigation.Onboarding, splashViewModel.navigation.value)
    }

    @Test
    fun `when not first launch and logged in then navigate to Main`(){
        whenever(preferencesRepository.isFirstLaunch()).thenReturn(false)
        whenever(authRepository.isLoggedIn()).thenReturn(true)
        splashViewModel.decideNavigation()
        assertEquals(SplashNavigation.Main, splashViewModel.navigation.value)
    }

    @Test
    fun `when not first launch and not logged in then navigate to Login`(){
        whenever(preferencesRepository.isFirstLaunch()).thenReturn(false)
        whenever(authRepository.isLoggedIn()).thenReturn(false)
    }

}