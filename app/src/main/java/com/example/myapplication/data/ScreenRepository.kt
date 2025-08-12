package com.example.myapplication.data

import com.example.myapplication.remote.networkmodel.Screen
import com.example.myapplication.remote.networkmodel.ScreenModel
import kotlinx.coroutines.flow.Flow
import retrofit2.Response

interface ScreenRepository {

    suspend fun getScreen(): Flow<Response<ScreenModel>>
}