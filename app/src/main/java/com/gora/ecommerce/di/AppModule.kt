package com.gora.ecommerce.di

import android.content.Context
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth
import com.gora.ecommerce.data.auth.AuthRepository
import com.gora.ecommerce.data.auth.FirebaseAuthRepository
import com.gora.ecommerce.data.prefs.PreferencesRepository
import com.gora.ecommerce.data.prefs.PreferencesRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule{

    @Provides
    fun provideFirebaseAuth(): FirebaseAuth =
        FirebaseAuth.getInstance()

    @Provides
    fun providesAuthRepository(
        firebaseAuth: FirebaseAuth): AuthRepository =
        FirebaseAuthRepository(firebaseAuth)

    @Provides
    fun providesSharedPreferences(
        @ApplicationContext context: Context):SharedPreferences =
        context.getSharedPreferences("Gora_prefs", Context.MODE_PRIVATE)

    @Provides
    fun providesPreferencesRepository(preferences: SharedPreferences): PreferencesRepository =
        PreferencesRepositoryImpl(preferences)
}