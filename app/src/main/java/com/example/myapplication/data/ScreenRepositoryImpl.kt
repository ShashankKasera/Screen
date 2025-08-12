package com.example.myapplication.data

import android.util.Log
import com.example.myapplication.remote.networkmodel.Screen
import com.example.myapplication.remote.networkmodel.ScreenModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.Response
import javax.inject.Inject

class ScreenRepositoryImpl@Inject constructor(private val dataSource: DataSource,):ScreenRepository {
    override suspend fun getScreen(): Flow<Response<ScreenModel>> = flow {
        Log.i("erjkn", " ScreenRepositoryImpl getScreen: ${dataSource.getScreen().body()}")
        emit(dataSource.getScreen())
    }
}