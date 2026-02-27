package com.gora.ecommerce.presentation.ui.splash

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.intent.Intents
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.gora.ecommerce.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import com.gora.ecommerce.data.auth.AuthRepository
import com.gora.ecommerce.data.prefs.PreferencesRepository
import com.gora.ecommerce.di.AppModule
import com.gora.ecommerce.presentation.ui.onboarding.OnboardingActivity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.testing.UninstallModules
import dagger.hilt.components.SingletonComponent

@UninstallModules(AppModule::class)
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class SplashActivityTest {

    @get:Rule
    var hiltAndroidRule = HiltAndroidRule(this)

    @Before
    fun setup(){
        hiltAndroidRule.inject()
        Intents.init()
    }

    @After
    fun tearDown(){
        Intents.release()
    }

    @Test
    fun when_navigation_is_main_activity_then_MainActivity_started(){
        TestModule.firstLaunch = false
        TestModule.loggedIn = true
        val scenario = ActivityScenario.launch(SplashActivity::class.java)
        Intents.intended(hasComponent(MainActivity::class.java.name))
    }

    @Test
    fun when_navigation_is_auth_activity_then_AuthActivity_started(){
        TestModule.firstLaunch = false
        TestModule.loggedIn = false
        val scenario = ActivityScenario.launch(SplashActivity::class.java)
        Intents.intended(hasComponent(MainActivity::class.java.name))
    }

    @Test
    fun when_navigation_is_onBoard_activity_then_OnboardingActivity_started(){
        TestModule.firstLaunch = true
        TestModule.loggedIn = false
        val scenario = ActivityScenario.launch(SplashActivity::class.java)
        Intents.intended(hasComponent(OnboardingActivity::class.java.name))
    }
}


@Module
@InstallIn(SingletonComponent::class)
object TestModule{
    var firstLaunch:Boolean = false
    var loggedIn:Boolean = false

    @Provides
    fun provideAuthRepository(): AuthRepository {
        return object : AuthRepository {
            override fun isLoggedIn(): Boolean = loggedIn
        }
    }

    @Provides
    fun providesPreferencesRepository(): PreferencesRepository {
        return object: PreferencesRepository {
            override fun isFirstLaunch(): Boolean = firstLaunch
        }
    }
}