package com.mariomanhique.serversentevents

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform