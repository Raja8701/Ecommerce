package com.gora.ecommerce.data.auth

interface AuthRepository {
    fun isLoggedIn(): Boolean
}