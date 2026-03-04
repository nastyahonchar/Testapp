package com.example.test_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform