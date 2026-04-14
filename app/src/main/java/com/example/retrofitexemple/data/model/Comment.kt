package com.example.retrofitexemple.data.model

import retrofit2.http.Body

data class Comment(
    val postId:Int,
    val id:Int,
    val name: String,
    val email:String,
    val body: String
)
