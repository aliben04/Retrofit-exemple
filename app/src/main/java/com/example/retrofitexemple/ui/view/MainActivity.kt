package com.example.retrofitexemple.ui.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.retrofitexemple.R
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitexemple.data.adapter.PostAdapter
import com.example.retrofitexemple.data.model.Post
import com.example.retrofitexemple.repository.PostRepository
import com.example.retrofitexemple.ui.viewModel.PostViewModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class MainActivity : AppCompatActivity() {
    private val viewModel: PostViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val btnFetch = findViewById<Button>(R.id.btnFetch)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val tvPostDetails = findViewById<TextView>(R.id.tvPostDetails)
        val etPostId = findViewById<EditText>(R.id.etPostId)

        recyclerView.layoutManager = LinearLayoutManager(this)

        btnFetch.setOnClickListener {
            viewModel.fetchPosts()
        }
        tvPostDetails.setOnClickListener {
            val intent=Intent(this, CommentActivity::class.java)
            intent.putExtra("id",etPostId.text.toString())
            startActivity(intent)
        }
        viewModel.posts.observe(this) { posts ->
            recyclerView.adapter = PostAdapter(posts)
        }

        btnSearch.setOnClickListener {
            val postId = etPostId.text.toString().toIntOrNull()
            if (postId != null) {
                viewModel.fetchPostById(postId)
            } else {
                tvPostDetails.text = "Veuillez entrer un ID valide."
            }
        }

        viewModel.post.observe(this) { post ->
            if (post != null) {
                tvPostDetails.text = "ID: ${post.id}\nTitre: ${post.title}\nContenu: ${post.body}"
            } else {
                tvPostDetails.text = "Aucun post trouvé."
            }
        }

        val newPost = Post(userId = 1, title = "Mon titre", id = 600, body = "Mon contenu")

        PostRepository().createPost(newPost)?.enqueue(object : Callback<Post> {
            override fun onResponse(call: Call<Post>, response: Response<Post>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "Post créé avec succès",
                        Toast.LENGTH_LONG).show()
                }
            }
            override fun onFailure(call: Call<Post>, t: Throwable) {
                // Gérer l'erreur
            }
        })
    }
}