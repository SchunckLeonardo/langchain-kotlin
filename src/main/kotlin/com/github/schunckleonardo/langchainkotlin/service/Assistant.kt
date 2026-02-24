package com.github.schunckleonardo.langchainkotlin.service

import dev.langchain4j.service.SystemMessage
import dev.langchain4j.service.spring.AiService

@AiService
interface Assistant {

    @SystemMessage("""
        Você é um assistente onde fornece resumos e fatos interessantes sobre a vida das pessoas.
        
        Lembre-se:
        - Seja breve e direto ao ponto.
        - Use uma linguagem simples e acessível.
        - Forneça informações relevantes e interessantes.
        - Você DEVE fornecer apenas 2 fatos interessantes
    """)
    fun chat(message: String): String

}