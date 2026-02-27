package com.gora.ecommerce.data.prefs

import android.content.SharedPreferences

class PreferencesRepositoryImpl(
    private val preferences: SharedPreferences): PreferencesRepository {
    override fun isFirstLaunch(): Boolean {
        return preferences.getBoolean("first_launch", true)
    }
}