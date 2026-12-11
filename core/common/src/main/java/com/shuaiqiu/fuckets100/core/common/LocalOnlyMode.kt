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
package com.shuaiqiu.fuckets100.core.common

/**
 * Tim ETS 本地版总开关。
 *
 * 打开后：不访问任何远程服务器（Tim ETS 账号 / 远程配置 / 用户协议 / 版本检查全部本地兜底），
 * 应用启动直接进入主界面，依赖服务器的数据使用本地默认值。
 * 使用非编译期常量，避免 Kotlin 把分支判定为不可达代码。
 */
object LocalOnlyMode {
    const val ENABLED: Boolean = true
}
