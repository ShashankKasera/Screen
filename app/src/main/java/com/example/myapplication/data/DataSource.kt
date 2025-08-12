package com.example.myapplication.data

import com.example.myapplication.remote.networkmodel.Screen
import com.example.myapplication.remote.networkmodel.ScreenModel
import retrofit2.Response
import retrofit2.http.GET

interface DataSource {

    @GET("916592cd-b0be-44d3-bb78-74844868ce17")
    suspend fun getScreen(): Response<ScreenModel>
}