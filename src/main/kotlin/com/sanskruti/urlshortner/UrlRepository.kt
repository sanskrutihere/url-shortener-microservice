package com.sanskruti.urlshortner

import org.springframework.data.jpa.repository.JpaRepository

interface UrlRepository : JpaRepository<Url, Long> {

    fun findByShortCode(shortCode: String): Url?
}
