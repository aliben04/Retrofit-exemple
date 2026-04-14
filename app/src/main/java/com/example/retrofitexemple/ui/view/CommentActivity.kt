package com.example.retrofitexemple.ui.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitexemple.R
import com.example.retrofitexemple.data.adapter.CommentAdapter
import com.example.retrofitexemple.ui.viewModel.CommentViewModel

class CommentActivity : AppCompatActivity() {

    private val viewModel: CommentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_comment)
        val commentId=findViewById<EditText>(R.id.etCommentId)
        val btnSearch=findViewById<Button>(R.id.btnSearch)
        val commentDetails=findViewById<TextView>(R.id.tvCommentDetails)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)
        viewModel.fetchComments()
        val id = intent.getStringExtra("id")?.toIntOrNull()

        if (id != null) {
            viewModel.comments.observe(this) { comment ->
                recyclerView.adapter =
                    CommentAdapter(comment.filter { it.postId == id })
            }
        }

        btnSearch.setOnClickListener {
            val comment_id=commentId.text.toString().toIntOrNull()
            if(comment_id!=null && viewModel.comments.value?.any{it.postId==id && it.id==comment_id}==true){
                viewModel.fetchCommentById(comment_id)

            }else{
                commentDetails.text = "Veuillez entrer un ID valide."
            }
        }
        viewModel.comment.observe(this){comment->
            if(comment!=null){
                commentDetails.text="ID: ${comment.id}\nname: ${comment.name}\nemail:${comment.email}\nContenu: ${comment.body}"
            }else{
                commentDetails.text="Aucun post trouvé."
            }

        }


    }
}