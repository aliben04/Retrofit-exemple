package com.example.retrofitexemple.repository

import com.example.retrofitexemple.data.model.Comment
import com.example.retrofitexemple.service.RetrofitApiCom

class CommentREpository {
    private val apiComment= RetrofitApiCom.api
    suspend fun getComments():List<Comment>?{
        return try {
            apiComment.getComment()
        }catch (e: Exception){
            null
        }
    }

    suspend fun getCommentById(idComment:Int): Comment?{
        return try {
            apiComment.getCommentById(idComment)
        }catch (e: Exception){
            null
        }
    }
}