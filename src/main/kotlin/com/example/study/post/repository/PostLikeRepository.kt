package com.example.study.post.repository

import com.example.study.post.domain.PostLike
import org.springframework.data.jpa.repository.JpaRepository

interface PostLikeRepository : JpaRepository<PostLike, Long> {
    fun findByPostId(postId: Long): PostLike?

    fun findAllByPostIdIn(postIds: List<Long>): List<PostLike>
}