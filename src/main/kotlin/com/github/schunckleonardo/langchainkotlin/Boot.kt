package com.github.schunckleonardo.langchainkotlin

import com.github.schunckleonardo.langchainkotlin.config.LangchainConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableConfigurationProperties(LangchainConfig::class)
@EnableFeignClients(basePackages = ["com.github.schunckleonardo.langchainkotlin.clients"])
class Boot

fun main(args: Array<String>) {
    runApplication<Boot>(*args)
}
