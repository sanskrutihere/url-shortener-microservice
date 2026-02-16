package com.sanskruti.urlshortner

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class UrlController(private val service: UrlService) {

    @PostMapping("/shorten")
    fun shorten(@RequestBody request: Map<String, String>): Url {
        val originalUrl = request["originalUrl"]
            ?: throw IllegalArgumentException("URL required")

        return service.createShortUrl(originalUrl)
    }

    @GetMapping("/{shortCode}")
    fun redirect(@PathVariable shortCode: String): ResponseEntity<Void> {

        val url = service.getOriginalUrl(shortCode)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity
            .status(302)
            .header("Location", url.originalUrl)
            .build()
    }
}
