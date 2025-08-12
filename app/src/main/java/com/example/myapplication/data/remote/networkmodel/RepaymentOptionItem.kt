package com.example.myapplication.remote.networkmodel

data class RepaymentOptionItem(
    val id: String,
    val type: String,
    val title: String,
    val subtitle: String,
    val meta: RepaymentMeta,
    val actions: Actions,
    val analytics: AnalyticsMap,
    val assets: RepaymentAssets? = null,
    val `class`: String
)
