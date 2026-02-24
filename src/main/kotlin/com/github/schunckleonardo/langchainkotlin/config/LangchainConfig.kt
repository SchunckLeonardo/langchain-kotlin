package com.github.schunckleonardo.langchainkotlin.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "langchain")
class LangchainConfig(
    val model: String,
    val key: String
)