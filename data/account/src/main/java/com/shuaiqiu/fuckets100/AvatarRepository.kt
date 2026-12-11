/*
 * Tim ETS —— 基于 Fuck ETS100（Fe）的修改版
 * Copyright (C) 2026 Tim
 * Copyright (C) 2026 LastStudio（原始项目）
 *
 * 本程序是自由软件：你可以依据 GNU 通用公共许可证第 3 版（或任何更新版本）的条款
 * 重新发布和/或修改它。本程序按“现状”提供，不附带任何担保。
 * 完整条款见项目根目录 LICENSE 文件。
 */
// SPDX-License-Identifier: GPL-3.0-or-later
package com.shuaiqiu.fuckets100

import android.content.Context
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import android.net.Uri
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

/**
 * 账号头像的加载与本地缓存。
 *
 * 网络与磁盘访问集中在此，界面层只接收 [Bitmap]。
 */
class AvatarRepository(
    private val context: Context,
) {
    suspend fun load(avatarUrl: String?, userId: Long?): ImageBitmap? {
        val version = AvatarCache.versionFrom(avatarUrl)
        val cached = AvatarCache.load(context, userId ?: -1L, version)
        if (cached != null) return cached
        if (avatarUrl.isNullOrBlank()) return null
        // Tim ETS 本地版：不下载远程头像，回退到本地默认头像。
        if (com.shuaiqiu.fuckets100.core.common.LocalOnlyMode.ENABLED) return null

        val resolved = if (avatarUrl.startsWith("/")) FeAccountApi.BASE_URL + avatarUrl else avatarUrl
        return try {
            val uri = Uri.parse(resolved)
            require(uri.scheme == "https" && uri.host == "api.lastudio.cc")
            withContext(Dispatchers.IO) {
                val connection = (URL(resolved).openConnection() as HttpURLConnection).apply {
                    connectTimeout = TIMEOUT_MS
                    readTimeout = TIMEOUT_MS
                    instanceFollowRedirects = false
                }
                try {
                    require(connection.responseCode == HttpURLConnection.HTTP_OK)
                    val bitmap = connection.inputStream.use { BitmapFactory.decodeStream(it) }
                        ?: return@withContext null
                    if (userId != null && version != null) {
                        AvatarCache.save(context, userId, version, bitmap)
                    }
                    bitmap.asImageBitmap()
                } finally {
                    connection.disconnect()
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            null
        }
    }

    private companion object {
        const val TIMEOUT_MS = 5_000
    }
}
