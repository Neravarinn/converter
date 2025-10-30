package com.universalconverter.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.universalconverter.model.ConversionResult
import com.universalconverter.model.ConversionType
import com.universalconverter.parser.ParsedInput
import com.universalconverter.parser.SmartInputParser
import com.universalconverter.repository.ConversionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConversionViewModel @Inject constructor(
    private val repository: ConversionRepository,
    private val parser: SmartInputParser
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ConversionUiState())
    val uiState: StateFlow<ConversionUiState> = _uiState.asStateFlow()
    
    private val _conversionHistory = MutableStateFlow<List<ConversionResult>>(emptyList())
    val conversionHistory: StateFlow<List<ConversionResult>> = _conversionHistory.asStateFlow()
    
    init {
        loadCurrencyRates()
    }
    
    fun onInputChanged(input: String) {
        _uiState.value = _uiState.value.copy(
            input = input,
            isLoading = false,
            error = null
        )
    }
    
    fun convert(input: String) {
        if (input.isBlank()) {
            _uiState.value = _uiState.value.copy(
                error = "Введите запрос для конвертации"
            )
            return
        }
        
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        
        viewModelScope.launch {
            try {
                val parsedInput = parser.parseInput(input)
                
                if (!parsedInput.isValid) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = parsedInput.errorMessage ?: "Ошибка при разборе ввода"
                    )
                    return@launch
                }
                
                val result = repository.convert(
                    parsedInput.value,
                    parsedInput.fromUnit,
                    parsedInput.toUnit,
                    parsedInput.conversionType
                )
                
                if (result != null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        result = result,
                        error = null
                    )
                    
                    // Add to history
                    val currentHistory = _conversionHistory.value.toMutableList()
                    currentHistory.add(0, result)
                    if (currentHistory.size > 50) { // Keep only last 50 conversions
                        currentHistory.removeAt(currentHistory.size - 1)
                    }
                    _conversionHistory.value = currentHistory
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Не удалось выполнить конвертацию"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Ошибка: ${e.message}"
                )
            }
        }
    }
    
    fun clearInput() {
        _uiState.value = _uiState.value.copy(
            input = "",
            result = null,
            error = null
        )
    }
    
    fun clearHistory() {
        _conversionHistory.value = emptyList()
    }
    
    fun getSuggestions(input: String): List<String> {
        return parser.suggestCorrections(input)
    }
    
    private fun loadCurrencyRates() {
        viewModelScope.launch {
            try {
                println("DEBUG: ConversionViewModel - Starting to load currency rates...")
                val result = repository.loadCurrencyRates()
                if (result.isSuccess) {
                    println("DEBUG: ConversionViewModel - Currency rates loaded successfully")
                    _uiState.value = _uiState.value.copy(
                        isRefreshingCurrency = false,
                        currencyRefreshMessage = "Курсы валют обновлены успешно"
                    )
                    // Clear message after 3 seconds
                    kotlinx.coroutines.delay(3000)
                    _uiState.value = _uiState.value.copy(currencyRefreshMessage = null)
                } else {
                    println("DEBUG: ConversionViewModel - Failed to load currency rates: ${result.exceptionOrNull()?.message}")
                    _uiState.value = _uiState.value.copy(
                        isRefreshingCurrency = false,
                        currencyRefreshMessage = "Ошибка загрузки курсов валют: ${result.exceptionOrNull()?.message ?: "Неизвестная ошибка"}"
                    )
                    // Clear message after 5 seconds
                    kotlinx.coroutines.delay(5000)
                    _uiState.value = _uiState.value.copy(currencyRefreshMessage = null)
                }
            } catch (e: Exception) {
                println("DEBUG: ConversionViewModel - Exception loading currency rates: ${e.message}")
                _uiState.value = _uiState.value.copy(
                    isRefreshingCurrency = false,
                    currencyRefreshMessage = "Ошибка загрузки курсов валют: ${e.message}"
                )
                // Clear message after 5 seconds
                kotlinx.coroutines.delay(5000)
                _uiState.value = _uiState.value.copy(currencyRefreshMessage = null)
            }
        }
    }
    
    fun retryCurrencyLoad() {
        _uiState.value = _uiState.value.copy(
            isRefreshingCurrency = true,
            currencyRefreshMessage = "Обновление курсов валют..."
        )
        loadCurrencyRates()
    }
}

data class ConversionUiState(
    val input: String = "",
    val result: ConversionResult? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isRefreshingCurrency: Boolean = false,
    val currencyRefreshMessage: String? = null
)
