package com.example.retrofitexemple.ui.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitexemple.data.model.Post
import com.example.retrofitexemple.repository.PostRepository
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {
    private val repository = PostRepository()
    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts

    fun fetchPosts() {
        viewModelScope.launch {
            _posts.value = repository.getPosts() ?: emptyList()
        }
    }
    private val _post = MutableLiveData<Post?>()
    val post: LiveData<Post?> = _post

    fun fetchPostById(postId: Int) {
        viewModelScope.launch {
            _post.value = repository.getPostById(postId)
        }
    }
}