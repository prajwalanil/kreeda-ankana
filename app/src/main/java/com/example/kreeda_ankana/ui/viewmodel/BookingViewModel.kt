package com.example.kreeda_ankana.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kreeda_ankana.data.model.BookingSlot
import com.example.kreeda_ankana.data.model.Team
import com.example.kreeda_ankana.data.repository.SportsRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class BookingViewModel(private val repository: SportsRepository) : ViewModel() {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val _selectedDate = MutableStateFlow(dateFormat.format(Date()))
    val selectedDate: StateFlow<String> = _selectedDate.asStateFlow()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val bookingSlots: StateFlow<List<BookingSlot>> = _selectedDate
        .flatMapLatest { date -> repository.getBookingSlots(date) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _bookingStatus = MutableSharedFlow<Result<Unit>>()
    val bookingStatus = _bookingStatus.asSharedFlow()

    fun selectDate(date: String) {
        _selectedDate.value = date
    }

    fun bookSlot(startTime: String, endTime: String, myTeam: Team?) {
        if (myTeam == null) {
            viewModelScope.launch { _bookingStatus.emit(Result.failure(Exception("Please create a team profile first"))) }
            return
        }

        viewModelScope.launch {
            val slot = BookingSlot(
                id = "${_selectedDate.value}_$startTime",
                teamId = myTeam.id,
                teamName = myTeam.name,
                startTime = startTime,
                endTime = endTime,
                date = _selectedDate.value,
                sportType = myTeam.sportPreference,
            )
            val result = repository.bookSlot(slot)
            _bookingStatus.emit(result)
        }
    }
}
