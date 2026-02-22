package com.example.study.post.service

import com.example.study.post.domain.PostLike
import com.example.study.post.dto.PostResponse
import com.example.study.post.repository.JsonPlaceholderClient
import com.example.study.post.repository.PostLikeRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PostService(
    private val jsonPlaceholderClient: JsonPlaceholderClient,
    private val postLikeRepository: PostLikeRepository
) {
    @Transactional(readOnly = true)
    fun getPost(page: Int, limit: Int = 10): List<PostResponse> {
        val posts = jsonPlaceholderClient.getPosts(page, limit)

        val postIds = posts.map { it.id }

        val likes = postLikeRepository.findAllByPostIdIn(postIds)

        val likedPostIds = likes.filter { it.state }.map { it.postId }.toSet()

        return posts.map { post ->
            post.apply {
                this.isLiked = likedPostIds.contains(this.id)
            }
        }
    }

    @Transactional
    fun toggleLike(postId: Long): Boolean {
        val postLike = postLikeRepository.findByPostId(postId)

        return if (postLike != null) {
            postLike.toggleState()
            postLike.state
        } else {
            val newLike = PostLike(postId = postId, state = true)
            postLikeRepository.save(newLike)
            true
        }
    }
}