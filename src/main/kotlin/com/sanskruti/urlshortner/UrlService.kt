package com.sanskruti.urlshortner

import org.springframework.stereotype.Service
import java.util.*

@Service
class UrlService(private val repository: UrlRepository) {

    fun createShortUrl(originalUrl: String): Url {
        val shortCode = UUID.randomUUID()
            .toString()
            .substring(0, 6)

        val url = Url(
            originalUrl = originalUrl,
            shortCode = shortCode
        )

        return repository.save(url)
    }

    fun getOriginalUrl(shortCode: String): Url? {
        return repository.findByShortCode(shortCode)
    }
}
