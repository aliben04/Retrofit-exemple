package com.example.retrofitexemple.service

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitApiCom {
    private const val base_url="https://jsonplaceholder.typicode.com/"

    val api: ApiComment by lazy {
        Retrofit.Builder()
            .baseUrl(base_url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiComment::class.java)
    }
}