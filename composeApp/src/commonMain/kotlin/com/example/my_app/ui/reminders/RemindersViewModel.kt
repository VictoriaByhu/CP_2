package com.example.my_app.ui.reminders

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import com.example.my_app.data.reminders.Reminder
import com.example.my_app.data.reminders.RemindersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Stable
internal class RemindersViewModel(
    private val remindersRepository: RemindersRepository
) : ViewModel() {

    private val _reminders = MutableStateFlow(remindersRepository.reminders)
    val reminders: StateFlow<List<Reminder>> = _reminders.asStateFlow()

    fun createReminder(title: String) {
        val trimmed = title.trim()
        if (trimmed.isNotEmpty()) {
            remindersRepository.createReminder(title = trimmed)
            refreshReminders()
        }
    }

    fun markReminder(id: Long, isCompleted: Boolean) {
        remindersRepository.markReminder(id = id, isCompleted = isCompleted)
        refreshReminders()
    }

    private fun refreshReminders() {
        _reminders.value = remindersRepository.reminders
    }
}
