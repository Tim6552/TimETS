#!/usr/bin/env bash
# Tim ETS 构建脚本
# Copyright (C) 2026 Tim
# SPDX-License-Identifier: GPL-3.0-or-later
#
# 用法：
#   ./build.sh                # 构建 Release APK（默认）
#   ./build.sh :app:assembleDebug
#   JAVA_HOME=/path/to/jdk21 ./build.sh
#
# 环境变量：
#   ANDROID_HOME / ANDROID_SDK_ROOT   Android SDK 路径
#   ANDROID_KEYSTORE_PATH             签名密钥库（可选，缺省用 ~/.android/debug.keystore）
#   ANDROID_KEYSTORE_PASSWORD         密钥库口令
#   ANDROID_KEY_ALIAS                 密钥别名
#   ANDROID_KEY_PASSWORD              密钥口令
#   EXPECTED_SIGNATURE_SHA256         运行时签名摘要（可选）

set -euo pipefail
cd "$(dirname "$0")"

if [ -n "${JAVA_HOME:-}" ]; then
  JAVA_CMD="$JAVA_HOME/bin/java"
else
  JAVA_CMD="java"
fi

TASKS="${*:-:app:assembleRelease}"

"$JAVA_CMD" -cp gradle/wrapper/gradle-wrapper.jar \
  org.gradle.wrapper.GradleWrapperMain $TASKS --no-daemon

echo
echo "构建完成，产物："
find app/build/outputs/apk -name "*.apk" -print 2>/dev/null || true
