package com.example.retrofitexemple.repository

import com.example.retrofitexemple.data.model.Post
import com.example.retrofitexemple.service.RetrofitInstance
import retrofit2.Call
import retrofit2.http.Body

class PostRepository {
    private val apiService= RetrofitInstance.instance
    suspend fun  getPosts(): List<Post>?{
        return try {
            apiService.getPosts()
        }catch (e: Exception){
            null
        }
    }
    suspend fun getPostById(postId: Int): Post? {
        return try {
            apiService.getPostById(postId)
        }catch (e: Exception){
            null
        }
    }

     fun createPost( newPost: Post): Call<Post>?{
        return try {
            apiService.createPost(newPost)
        }catch (e: Exception){
            null
        }
    }
}