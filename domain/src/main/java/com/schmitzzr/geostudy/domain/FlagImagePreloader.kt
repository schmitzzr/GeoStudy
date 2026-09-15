package com.schmitzzr.geostudy.domain

interface FlagImagePreloader {
    suspend fun preload(urls: List<String>)
}