package org.regrv.pstore.viewmodel.password

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import org.regrv.pstore.data.db.PasswordRecordRepository
import org.regrv.pstore.domain.entity.PasswordRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    object Error : UiState()
    data class Data(val record: PasswordRecord) : UiState()
}

class PasswordDetailsViewModel constructor(
    private val passwordRecordRepository: PasswordRecordRepository,
) : ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state = _state.asStateFlow()

    fun loadPasswordRecord(id: String?) {
        viewModelScope.launch(Dispatchers.IO) {
            _state.emit(UiState.Loading)

            if (id == null) {
                return@launch // error here
            }

            val record = passwordRecordRepository.findById(id)

            if (record == null) {
                _state.emit(UiState.Error)
            } else {
                _state.emit(UiState.Data(record))
            }
        }
    }

    fun deleteEntity(record: PasswordRecord) {
        viewModelScope.launch(Dispatchers.IO) {
            passwordRecordRepository.movePasswordToTrash(record)
        }
    }
}