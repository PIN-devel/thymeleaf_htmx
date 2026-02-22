package com.example.study.config

import com.example.study.post.repository.JsonPlaceholderClient
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestClient
import org.springframework.web.client.support.RestClientAdapter
import org.springframework.web.service.invoker.HttpServiceProxyFactory
import org.springframework.web.service.invoker.createClient

@Configuration
class RestClientConfig {
    @Bean
    fun jsonPlaceholderClient(): JsonPlaceholderClient {
        val resClient = RestClient.builder()
            .baseUrl("https://jsonplaceholder.typicode.com")
            .requestInterceptor { request, body, execution ->
                println(">>> [Network Request] ${request.method} ${request.uri}") // 가장 확실한 stdout 출력
                val response = execution.execute(request, body)
                println(">>> [Network Response] ${response.statusCode}")
                response
            }
            .build()

        val adapter = RestClientAdapter.create(resClient)
        val factory = HttpServiceProxyFactory.builderFor(adapter).build()

        return factory.createClient<JsonPlaceholderClient>()
    }
}