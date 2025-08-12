package com.example.myapplication.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.state.ApiState
import com.example.myapplication.core.state.asResult
import com.example.myapplication.data.ScreenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.myapplication.core.state.Result
import com.example.myapplication.remote.networkmodel.RepaymentOptionItem
import com.example.myapplication.ui.model.ComponentsItems
import com.example.myapplication.ui.model.ComponentsItemsListMapper
import com.example.myapplication.ui.model.ComponentsItemsMapper
import com.example.myapplication.ui.model.ScreenData
import com.example.myapplication.ui.model.ScreenMapper

@HiltViewModel
class ScreenViewModel @Inject constructor(
    private val screenRepository: ScreenRepository,
    private val screenMapper: ScreenMapper
) : ViewModel() {

    private val _apiState = MutableStateFlow<ApiState>(ApiState.Loading)
    val apiState: StateFlow<ApiState> = _apiState.asStateFlow()



    private val _ScreenData = MutableStateFlow<ScreenData>(ScreenData())
    val screenData: StateFlow<ScreenData> = _ScreenData.asStateFlow()

    fun getUser() {
        viewModelScope.launch {
            screenRepository.getScreen().asResult().collect { result ->
                when (result) {
                    is Result.Loading -> _apiState.emit(ApiState.Loading)

                    is Result.Success -> {
                        Log.i("erjkn", "getUser: ${result.data.screen.sections.items.get(0).components.items}")

                        val data = screenMapper.map(result.data.screen)
                        _ScreenData.value=data
                        _apiState.emit(ApiState.Success)
                    }

                    is Result.Error -> {
                        _apiState.emit(ApiState.Error(result.exception?.message.orEmpty()))
                    }
                }
            }
        }
    }


}
