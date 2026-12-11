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
package com.shuaiqiu.fuckets100.navigation

import android.os.Parcelable
import androidx.navigation3.runtime.NavKey
import kotlinx.parcelize.Parcelize

sealed interface FeRoute : NavKey, Parcelable {
    @Parcelize
    data object Main : FeRoute

    @Parcelize
    data object Activation : FeRoute

    @Parcelize
    data object CloudActivation : FeRoute

    @Parcelize
    data object Account : FeRoute

    @Parcelize
    data class AccountBindings(val isEtingshuo: Boolean) : FeRoute

    @Parcelize
    data object AccountChangePassword : FeRoute

    @Parcelize
    data object AccountDevices : FeRoute

    @Parcelize
    data object AccountSessions : FeRoute

    @Parcelize
    data object GeneralSettings : FeRoute

    @Parcelize
    data object ThemeSettings : FeRoute

    @Parcelize
    data object About : FeRoute

    @Parcelize
    data object Legal : FeRoute

    @Parcelize
    data class Answer(val paperKey: String) : FeRoute

    @Parcelize
    data class RemoteContent(
        val announcementTitle: String,
        val announcementMessage: String,
        val announcementUpdatedAt: String,
        val announcementUrl: String,
        val changelogTitle: String,
        val changelogSummary: String,
        val changelogContent: String = "",
    ) : FeRoute
}
