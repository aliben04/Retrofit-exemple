package com.example.retrofitexemple.service

import com.example.retrofitexemple.data.model.Comment
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiComment {
    @GET("comments")
    suspend fun getComment():List<Comment>

    @GET("comments/{id}")
    suspend fun getCommentById(@Path("id") idComment:Int): Comment
}