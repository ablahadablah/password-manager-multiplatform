package org.regrv.pstore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import org.regrv.pstore.domain.usecase.InvalidMasterPasswordException
import org.regrv.pstore.domain.usecase.VerifyMasterPasswordUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

sealed class AuthEvent {
    object LoginSuccess : AuthEvent()
    sealed class Error(val msg: String?) : AuthEvent() {
        object InvalidMasterPassword : Error(null)
        class Unknown(msg: String? = null) : Error(msg)
    }
}

class AuthViewModel(
    private val verifyMasterPasswordUseCase: VerifyMasterPasswordUseCase
) : ViewModel() {
    private val _events = Channel<AuthEvent>()
    val events = _events.receiveAsFlow()

    fun verifyMasterPassword(password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val valid = verifyMasterPasswordUseCase.verifyMasterPassword(password)
                if (valid) {
                    _events.send(AuthEvent.LoginSuccess)
                } else {
                    _events.send(AuthEvent.Error.InvalidMasterPassword)
                }
            } catch (e: InvalidMasterPasswordException) {
                _events.send(AuthEvent.Error.InvalidMasterPassword)
            } catch (e: SecurityException) {
                _events.send(AuthEvent.Error.InvalidMasterPassword)
            } catch (e: Exception) {
                _events.send(AuthEvent.Error.Unknown())
            }
        }
    }
}
