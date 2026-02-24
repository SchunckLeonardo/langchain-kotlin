package com.github.schunckleonardo.langchainkotlin.controller

import com.github.schunckleonardo.langchainkotlin.model.dto.ChatRequestDTO
import com.github.schunckleonardo.langchainkotlin.service.Assistant
import dev.langchain4j.model.chat.ChatModel
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/chat")
class ChatController(
    private val assistant: Assistant
) {

    @PostMapping
    fun chat(
        @RequestBody dto: ChatRequestDTO
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(assistant.chat(dto.message))
    }

}