package com.github.schunckleonardo.langchainkotlin.clients

import com.github.schunckleonardo.langchainkotlin.model.dto.TavilyClientRequestDTO
import com.github.schunckleonardo.langchainkotlin.model.dto.TavilyClientResponseDTO
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod

@FeignClient(
    name = "tavilyClient",
    url = "\${tavily.baseUrl}"
)
interface TavilyClient {

    @RequestMapping(method = [RequestMethod.POST], path = ["/search"])
    fun search(
        @RequestHeader("Authorization") authorization: String,
        @RequestBody request: TavilyClientRequestDTO
    ): TavilyClientResponseDTO

}