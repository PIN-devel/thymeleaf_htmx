package com.example.study.post.dto

data class PostResponse(
    val userId: Long,
    val id: Long,
    val title: String,
    val body: String,
    var isLiked: Boolean = false,
)
