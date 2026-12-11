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

/** 尚未登录 (或登录状态已失效) 时抛出。 */
class FeAccountNotAuthenticatedException : Exception("请先登录 Tim ETS 账号")
