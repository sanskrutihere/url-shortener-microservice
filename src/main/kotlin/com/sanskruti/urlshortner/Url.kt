package com.sanskruti.urlshortner

import jakarta.persistence.*

@Entity
data class Url(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val originalUrl: String,

    @Column(nullable = false, unique = true)
    val shortCode: String
)
