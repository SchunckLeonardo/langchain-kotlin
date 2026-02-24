package com.github.schunckleonardo.langchainkotlin.config

import dev.langchain4j.model.chat.ChatModel
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AgentModelConfig(
    private val langchainConfig: LangchainConfig
) {

    @Bean
    fun agentModel(): ChatModel {
        return GoogleAiGeminiChatModel.builder()
            .apiKey(langchainConfig.key)
            .modelName(langchainConfig.model)
            .temperature(0.0)
            .build()
    }

}