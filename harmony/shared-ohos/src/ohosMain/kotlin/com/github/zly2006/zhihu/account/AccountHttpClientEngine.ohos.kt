package com.github.zly2006.zhihu.account

import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.config
import io.ktor.client.engine.curl.Curl

internal actual val accountHttpClientEngineFactory: HttpClientEngineFactory<*> =
    Curl.config {
        caPath = "/etc/security/certificates"
    }
