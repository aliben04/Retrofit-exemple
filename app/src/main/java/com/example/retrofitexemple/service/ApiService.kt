package com.example.retrofitexemple.service

import com.example.retrofitexemple.data.model.Post
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Call

interface ApiService {
    @GET("posts")
    suspend fun getPosts():List<Post>

    @GET("posts/{id}")
    suspend fun getPostById(@Path("id")postId: Int): Post

    @POST("posts")
    fun createPost(@Body newPost: Post): Call<Post>
}