package com.github.schunckleonardo.langchainkotlin.service

interface JobSearchService {

    fun search(query: String): String

}