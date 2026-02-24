package com.github.schunckleonardo.langchainkotlin.model.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class TavilyClientRequestDTO(
    val query: String,

    @JsonProperty("search_depth")
    val searchDepth: String = "advanced",

    @JsonProperty("include_answer")
    val includeAnswer: String = "basic"
)
