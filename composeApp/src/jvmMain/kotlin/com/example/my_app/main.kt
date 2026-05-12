package com.example.my_app

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.my_app.ui.root.AppScaffold
import com.example.my_app.ui.theme.AppTheme
import com.example.my_app.di.initKoin

fun main() = application {
    initKoin { printLogger() }
    Window(
        onCloseRequest = ::exitApplication,
        title = "Organise",
    ) {
        AppTheme {
            AppScaffold()
        }
    }
}