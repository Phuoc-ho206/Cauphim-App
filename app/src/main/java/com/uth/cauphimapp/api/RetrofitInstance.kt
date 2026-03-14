package com.uth.cauphimapp.api

import com.uth.cauphimapp.utils.Constants.BASE_URL
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    // Sử dụng 'lazy' để Retrofit chỉ được khởi tạo 1 lần duy nhất khi cần đến (chuẩn Singleton)
    val api: MovieApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Tự động dịch JSON thành Object
            .build()
            .create(MovieApi::class.java)
    }
}