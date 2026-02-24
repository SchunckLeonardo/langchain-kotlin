package com.github.schunckleonardo.langchainkotlin.service

import com.github.schunckleonardo.langchainkotlin.model.dto.TavilyClientResponseDTO

interface TavilyService {

    fun search(query: String): TavilyClientResponseDTO

}