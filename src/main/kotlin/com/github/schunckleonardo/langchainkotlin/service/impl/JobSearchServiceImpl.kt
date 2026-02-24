package com.github.schunckleonardo.langchainkotlin.service.impl

import com.github.schunckleonardo.langchainkotlin.service.JobSearchService
import com.github.schunckleonardo.langchainkotlin.service.TavilyService
import org.springframework.stereotype.Service

@Service
class JobSearchServiceImpl(
    private val tavilyService: TavilyService
): JobSearchService {

    override fun search(query: String): String {
        return tavilyService.search(query).answer ?: ""
    }

}