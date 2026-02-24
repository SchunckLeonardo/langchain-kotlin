package com.github.schunckleonardo.langchainkotlin

import com.github.schunckleonardo.langchainkotlin.config.LangchainConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication

@SpringBootApplication
@EnableConfigurationProperties(LangchainConfig::class)
class Boot

fun main(args: Array<String>) {
    runApplication<Boot>(*args)
}
