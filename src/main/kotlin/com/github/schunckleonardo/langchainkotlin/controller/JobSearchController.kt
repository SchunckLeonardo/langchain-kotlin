package com.github.schunckleonardo.langchainkotlin.controller

import com.github.schunckleonardo.langchainkotlin.service.JobSearchService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/job-search")
class JobSearchController(
    private val jobSearchService: JobSearchService
) {

    @PostMapping
    fun search(
        @RequestBody query: String
    ): ResponseEntity<String> {
        return ResponseEntity.ok(jobSearchService.search(query))
    }

}