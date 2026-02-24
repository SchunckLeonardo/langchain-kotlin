package com.github.schunckleonardo.langchainkotlin.model.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty

@JsonIgnoreProperties(ignoreUnknown = true)
data class TavilyClientResponseDTO(
    val query: String,
    val answer: String?,

    @JsonProperty("response_time")
    val responseTime: Long,

    @JsonProperty("request_id")
    val requestId: String
)
