package com.example.myapplication.remote.networkmodel

data class Section(
    val id: String,
    val type: String,
    val title: String,
    val subtitle: String,
    val assets: SectionAssets?,
    val components: Components,
    val `class`: String
)
