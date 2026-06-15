package org.izv.acm.mockapi.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.launch
import org.izv.acm.mockapi.AcmApplication
import org.izv.acm.mockapi.data.UsersRepository
import org.izv.acm.mockapi.model.User
import retrofit2.HttpException
import java.io.IOException

sealed interface UsersUiState {
    data class Success(val users: List<User>) : UsersUiState
    object Error : UsersUiState
    object Loading : UsersUiState
}

class UsersViewModel(private val usersRepository: UsersRepository) : ViewModel() {

    var usersUiState: UsersUiState by mutableStateOf(UsersUiState.Loading)
        private set

    init {
        getUsers()
    }

    fun getUsers() {
        viewModelScope.launch {
            usersUiState = UsersUiState.Loading
            usersUiState = try {
                val listaCompleta = usersRepository.getUsers()
                val listaLimitada = listaCompleta.take(10)

                UsersUiState.Success(listaLimitada)
            } catch (e: IOException) {
                UsersUiState.Error
            } catch (e: HttpException) {
                UsersUiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as AcmApplication)
                val usersRepository = application.container.usersRepository
                UsersViewModel(usersRepository = usersRepository)
            }
        }
    }
}