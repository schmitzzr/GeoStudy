package com.schmitzzr.geostudy.presentation.util

fun Long.toFormattedNumber(): String {
    return "%,d".format(this)
}

