package com.example.myapplication.di

import android.content.Context
import androidx.room.Room
import com.example.myapplication.core.Constants
import com.example.myapplication.data.DataSource
import com.example.myapplication.data.ScreenRepository
import com.example.myapplication.data.ScreenRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    @Named("BASE_URL")
    fun provideBaseUrl(): String = Constants.BASE_URL

    @Provides
    fun provideRetrofit(@Named("BASE_URL") baseUrl: String): Retrofit =
        Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    fun provideDataSource(retrofit: Retrofit): DataSource = retrofit.create(DataSource::class.java)

    @Provides
    fun provideScreenRepository(screenRepositoryImpl: ScreenRepositoryImpl): ScreenRepository =
        screenRepositoryImpl
}