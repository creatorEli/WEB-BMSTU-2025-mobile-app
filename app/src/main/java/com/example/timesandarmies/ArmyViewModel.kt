package com.example.timesandarmies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch



//class ArmyViewModel(
//    private val armyRepository: ArmyRepository
//)

class ArmyViewModel(
    private val armyRepository: ArmyRepositoryImpl = ArmyRepositoryImpl()
) : ViewModel() {

    private val _armyUIState = MutableStateFlow<List<Army>>(emptyList())
    val armyUIState: StateFlow<List<Army>> = _armyUIState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _searchQuery = MutableStateFlow("") // Храним поисковый запрос
    val searchQuery = _searchQuery.asStateFlow()

    fun getAllArmies(searchNameArmy: String? = null) {
        _isLoading.value = true
        _error.value = null

        viewModelScope.launch {
            try {
                armyRepository.getAllArmies(searchNameArmy)
                    .collect { armies ->
                        _armyUIState.value = armies
                        _isLoading.value = false
                    }
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки: ${e.message}"
                _isLoading.value = false
                _armyUIState.value = emptyList()
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}



//class ArmyViewModel (private val armyRepository: ArmyRepositoryImpl = ArmyRepositoryImpl() ) : ViewModel() {
//    private val _armyUIState = MutableStateFlow(emptyList<Army>())
//    val armyUIState: StateFlow<List<Army>> = _armyUIState.asStateFlow()
//
//    fun getAllArmies(){
//        viewModelScope.launch(CoroutineExceptionHandler { _, exception ->
//            println("CoroutineExceptionHandler got $exception") }) {
//            armyRepository.getAllArmies()
//                .collect { armies ->
//                    _armyUIState.value = armies
//                }
//            }
//    }
//
//}