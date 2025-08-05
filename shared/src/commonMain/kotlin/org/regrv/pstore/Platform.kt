package org.regrv.pstore

import org.koin.dsl.module

val platformModule = module {}

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform