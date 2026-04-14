package com.example.retrofitexemple.ui.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitexemple.data.model.Comment
import com.example.retrofitexemple.repository.CommentREpository
import kotlinx.coroutines.launch

class CommentViewModel: ViewModel() {
    private val repository= CommentREpository()

    private val _comments= MutableLiveData<List<Comment>>()
    val comments: LiveData<List<Comment>> = _comments


    fun fetchComments(){
        viewModelScope.launch {
            _comments.value=repository.getComments() ?: emptyList()
        }
    }
    private val _comment= MutableLiveData<Comment?>()
    val comment: LiveData<Comment?> = _comment

    fun fetchCommentById(commentId:Int){
        viewModelScope.launch {
            _comment.value=repository.getCommentById(commentId)
        }
    }


}