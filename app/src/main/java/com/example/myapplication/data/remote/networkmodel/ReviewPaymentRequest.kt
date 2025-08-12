package com.example.myapplication.remote.networkmodel

data class ReviewPaymentRequest(
    val amountTAD: String,
    val includePolicy: Boolean,
    val payingOutStandingAmount: Boolean,
    val paymentType: String
)

