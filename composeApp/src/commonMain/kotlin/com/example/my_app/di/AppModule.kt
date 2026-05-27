package com.example.my_app.di

import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.Settings
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.binds
import org.koin.dsl.module
import com.example.my_app.data.about.AboutRepository
import com.example.my_app.data.about.Platform
import com.example.my_app.data.reminders.RemindersRepository
import com.example.my_app.data.common.preferences.AppPreferences
import com.example.my_app.data.common.preferences.Preferences
import com.example.my_app.ui.about.AboutViewModel
import com.example.my_app.ui.reminders.RemindersViewModel

private fun createSettings() : Settings = Settings()
val dataModule = module {
    single { createSettings() } binds arrayOf(Settings::class, ObservableSettings::class)
    singleOf(::AppPreferences) bind Preferences::class
    singleOf(::RemindersRepository)
}
val appModule = module {
    includes(dataModule)
    single { Platform() }
    singleOf(::AboutRepository)
    viewModelOf(::AboutViewModel)
    viewModelOf(::RemindersViewModel)
}
