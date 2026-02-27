package com.gora.ecommerce.data.prefs

interface PreferencesRepository {
    fun  isFirstLaunch(): Boolean
}