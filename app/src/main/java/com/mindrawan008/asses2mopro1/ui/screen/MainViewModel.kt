package com.mindrawan008.asses2mopro1.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindrawan008.asses2mopro1.database.RentalMobilDao
import com.mindrawan008.asses2mopro1.model.RentalMobil
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val dao: RentalMobilDao
) : ViewModel() {

    val data: StateFlow<List<RentalMobil>> =
        dao.getRental().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = emptyList()
        )

    fun delete(rentalMobil: RentalMobil) {

        viewModelScope.launch {
            dao.delete(rentalMobil)
        }
    }
}