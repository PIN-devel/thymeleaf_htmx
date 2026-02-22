package com.example.study.post.controller

import com.example.study.post.service.PostService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
class PostController(private val postService: PostService) {
    @GetMapping("/")
    fun index(model: Model): String {
        val posts = postService.getPost(page = 1)
        model.addAttribute("posts", posts)
        model.addAttribute("nextPage", 2)

        return "index"
    }

    @GetMapping("/posts")
    fun getPosts(@RequestParam(defaultValue = "1") page: Int, model: Model): String {
        val posts = postService.getPost(page = page)
        model.addAttribute("posts", posts)
        model.addAttribute("nextPage", page + 1)

        return "fragments/post-list :: post-list"
    }

    @PostMapping("/posts/{postId}/like")
    fun toggleLike(@PathVariable postId: Long, model: Model): String {
        val isLiked = postService.toggleLike(postId)
        model.addAttribute("postId", postId)
        model.addAttribute("isLiked", isLiked)
        print("toggleLike :: isLiked: $isLiked")
        return "fragments/like-button :: like-button"
    }
}