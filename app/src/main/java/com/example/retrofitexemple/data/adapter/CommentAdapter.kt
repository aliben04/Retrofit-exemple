package com.example.retrofitexemple.data.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitexemple.data.model.Comment
import com.example.retrofitexemple.R

class CommentAdapter(private val comments:List<Comment>): RecyclerView.Adapter<CommentAdapter.CommentViewHolder>() {
    class CommentViewHolder(view: View): RecyclerView.ViewHolder(view){
        val name: TextView=view.findViewById(R.id.name)
        val email: TextView=view.findViewById(R.id.email)
        val body: TextView=view.findViewById(R.id.commentBody)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CommentViewHolder {
        val view=LayoutInflater.from(parent.context).inflate(R.layout.item_comment, parent, false)
        return CommentViewHolder(view)
    }

    override fun onBindViewHolder(holder: CommentAdapter.CommentViewHolder, position: Int) {
        val comment=comments[position]
        holder.name.text=comment.name
        holder.email.text=comment.email
        holder.body.text=comment.body
    }

    override fun getItemCount(): Int {
        return comments.size
    }
}