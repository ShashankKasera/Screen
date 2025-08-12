package com.example.myapplication.remote.networkmodel

data class RepaymentMeta(
    val displayAmount: String? = null,
    val amount: String? = null,
    val reviewPaymentRequest: com.example.myapplication.remote.networkmodel.ReviewPaymentRequest? = null,
    val hintText: String? = null,
    val requestBody: com.example.myapplication.remote.networkmodel.RequestBody? = null,
    val hint: String? = null,
    val infoStartColor: String? = null,
    val infoEndColor: String? = null,
    val info: String? = null,
    val locked: Boolean? = null
)
