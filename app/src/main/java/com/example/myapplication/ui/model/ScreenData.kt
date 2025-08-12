package com.example.myapplication.ui.model

data class ScreenData(
    val defaultText: String?="",
    val title: String?="",
    val subtitle: String?="",
    val assetsIcon: String?="",
    val componentsItemsList: List<ComponentsItems>?= listOf(),
)
