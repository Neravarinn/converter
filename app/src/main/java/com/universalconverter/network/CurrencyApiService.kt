package com.universalconverter.network

import com.universalconverter.model.CurrencyResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface CurrencyApiService {
    
    @GET("v1/currencies/usd.json")
    suspend fun getUsdRates(): Response<CurrencyResponse>
    
    @GET("v1/currencies/{currency}.json")
    suspend fun getCurrencyRates(@Path("currency") currency: String): Response<CurrencyResponse>
    
    @GET("{date}/v1/currencies/usd.json")
    suspend fun getUsdRatesByDate(@Path("date") date: String): Response<CurrencyResponse>
}
