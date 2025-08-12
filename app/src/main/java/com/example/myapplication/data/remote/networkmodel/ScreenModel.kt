package com.example.myapplication.remote.networkmodel

data class ScreenModel(
    val screen: Screen,
    val subScreens: Map<String, SubScreen>
)

