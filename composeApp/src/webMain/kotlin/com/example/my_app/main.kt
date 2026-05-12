package com.example.my_app

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.example.my_app.ui.root.AppScaffold
import com.example.my_app.di.initKoin
import com.example.my_app.ui.theme.AppTheme

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initKoin { printLogger() }
    ComposeViewport("composeTarget") {
        AppTheme {
            AppScaffold()
        }
    }
}
