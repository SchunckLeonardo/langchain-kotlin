package com.github.schunckleonardo.langchainkotlin.service.impl

import com.github.schunckleonardo.langchainkotlin.clients.TavilyClient
import com.github.schunckleonardo.langchainkotlin.model.dto.TavilyClientRequestDTO
import com.github.schunckleonardo.langchainkotlin.model.dto.TavilyClientResponseDTO
import com.github.schunckleonardo.langchainkotlin.service.TavilyService
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class TavilyServiceImpl(
    private val tavilyClient: TavilyClient,
    @Value("\${tavily.key}") private val tavilyKey: String
): TavilyService {

    override fun search(query: String): TavilyClientResponseDTO {
        val authorization = "Bearer $tavilyKey"
        return tavilyClient.search(authorization, TavilyClientRequestDTO(query))
    }

}