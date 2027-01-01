package com.github.zly2006.zhihu.account

import androidx.compose.runtime.Composable
import com.github.zly2006.zhihu.platform.platformName

actual val isLoginRiskControlSupported: Boolean = false

@Composable
actual fun LoginRiskControlPane(
    url: String,
    cookies: Map<String, String>,
    onCookiesChanged: (Map<String, String>) -> Unit,
): Unit = error("$platformName 暂不支持登录风控验证")
