package com.example.study.post.repository

import com.example.study.post.dto.PostResponse
import org.springframework.cache.annotation.Cacheable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.service.annotation.GetExchange
import org.springframework.web.service.annotation.HttpExchange

@HttpExchange("/posts")
interface JsonPlaceholderClient {

    @Cacheable(cacheNames = ["externalPosts"], key ="#page + '-' + #limit")
    @GetExchange
    fun getPosts(
        @RequestParam("_page") page: Int,
        @RequestParam("_limit") limit: Int
    ): List<PostResponse>
}