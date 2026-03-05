package com.danp1925.kmpdemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform