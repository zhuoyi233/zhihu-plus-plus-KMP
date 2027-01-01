package com.github.zly2006.zhihu.account

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.ArkUIView
import androidx.compose.ui.interop.InteropContainer
import androidx.compose.ui.napi.js
import androidx.compose.ui.napi.jsFunction
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.serialization.json.Json

actual val isLoginRiskControlSupported: Boolean = true

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun LoginRiskControlPane(
    url: String,
    cookies: Map<String, String>,
    onCookiesChanged: (Map<String, String>) -> Unit,
) {
    val notify by rememberUpdatedState(onCookiesChanged)
    val sync = remember(url) {
        jsFunction<Unit, String, Unit> { header ->
            if (!header.isNullOrBlank()) notify(parseCookieAssignments(header))
        }
    }
    DisposableEffect(sync) {
        onDispose { sync.dispose() }
    }
    // Only seed ArkWeb once. Cookie updates must not reload a challenge in progress.
    val params = remember(url) {
        js {
            "url"(url)
            "cookies"(Json.encodeToString(cookies))
            "onCookiesChanged"(sync.jsValue)
        }
    }
    ArkUIView(
        name = "zhihu_login_verification",
        modifier = Modifier.fillMaxSize(),
        parameter = params,
        container = InteropContainer.FORE,
    )
}
