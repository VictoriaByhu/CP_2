package com.example.my_app

import com.example.my_app.data.about.Platform

class Greeting {
    private val platform = Platform()

    fun greet(): String {
        return "Hello, ${platform.osName}!"
    }
}