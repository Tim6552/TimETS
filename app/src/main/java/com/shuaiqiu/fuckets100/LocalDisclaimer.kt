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

/** Tim ETS 内置公告：免责声明与使用规范（纯本地，不依赖服务器）。 */
object LocalDisclaimer {
    const val VERSION = "disclaimer_v1"
    const val TITLE = "免责声明与使用规范"
    const val UPDATED_AT = "本次公告：免责声明与使用规范"

    val MESSAGE: String = listOf(
        "1. 学习交流定位：本工具仅供技术交流、英语学习复习核对与作业错题排查参考，严禁将本软件用于任何形式的正式考试作弊等违规用途。",
        "2. 正版教育支持：使用前请确保你已拥有科大讯飞 e听说 平台的合法正版服务使用权限，尊重软件版权。",
        "3. 接口更新免责：若因官方客户端协议调整导致暂时不可用，请关注 Dev 与更新日志等待版本适配。",
    ).joinToString("\n\n")
}
