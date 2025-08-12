package com.example.myapplication.remote.networkmodel

data class AnalyticsEvent(
    val event: String,
    val properties: Map<String, Any?>,
    val `class`: String
)
