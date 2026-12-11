# Tim ETS

Tim ETS 是一个面向英语学习复习场景的 Android 客户端，基于开源项目 **Fuck ETS100（Fe）** 修改而来，按 **GNU General Public License v3.0 or later** 发布。

> 本项目仅供技术交流、英语学习复习核对与作业错题排查参考，严禁用于任何形式的正式考试作弊。
> 使用前请确保你已拥有科大讯飞 e 听说平台的合法正版服务权限。

## 功能

- **答题**：读取 e 听说作业，下载题目并解析出参考答案，支持本地题库与云端作业两种来源。
- **首页**：账号状态、运行模式（Shizuku / Root / 漏洞直读 / 云端）、快捷入口。
- **设置**：激活方式、主题与配色、通用设置、账号、免责声明与使用规范。
- **云端模式**：使用 e 听说账号登录后在线拉取作业列表与题目（需要网络）。
- **本地模式**：Shizuku / Root / 漏洞直读三种本地读取方式，不依赖任何自建服务器。

## 与上游项目的差异

本项目在上游 2.3.6 的基础上做了以下调整（详细清单见 [修改清单.md](修改清单.md)）：

| 类别 | 调整 |
| --- | --- |
| 品牌 | 应用名改为 Tim ETS，界面内旧名称统一替换 |
| 授权 | 移除原双版本扫码授权系统（`:core:license`、`:feature:license`），安装即用 |
| 联网 | 移除 LastStudio 账号、远程配置、强制更新、公告、法务协议等自建服务依赖；保留 e 听说云端模式所需的官方接口 |
| 入口 | 移除“自动完成”、捐赠支持、官方网站、官方网盘入口 |
| 合规 | 内置“免责声明与使用规范”启动公告 |

## 目录结构

```
TimETS-OpenSource/
├── app/                        应用壳：MainActivity、FeApplication、导航装配、Hilt 模块
├── core/
│   ├── common/                 通用工具；LocalOnlyMode（本地模式总开关）
│   ├── designsystem/           Material 3 Expressive 设计系统组件
│   ├── model/                  领域模型（ActivationMode、UpdateStatus 等）
│   ├── navigation/             路由定义 FeRoute
│   ├── platform/               Shizuku / Root / Native 桥接与完整性校验
│   └── settings/               SharedPreferences 设置项
├── data/
│   ├── account/                Tim ETS 账号体系（已本地化为占位实现）
│   ├── content/                远程配置与法务协议（已本地化）
│   └── ets100/                 e 听说接口、题目解析、本地解析器授权
├── feature/
│   ├── account/                账号相关页面
│   ├── activation/             激活方式选择
│   ├── home/                   首页
│   ├── onboarding/             首次引导（默认跳过）
│   ├── read/                   答题、云端作业、导出
│   ├── settings/               设置、关于、免责声明
│   └── shared/                 跨功能共享组件
├── baselineprofile/            Baseline Profile 生成模块
├── config/  scripts/  tools/   运行配置与辅助脚本
├── build.sh                    一键构建脚本
├── LICENSE                     GNU GPL v3.0 全文
├── NOTICE                      原始项目版权与第三方依赖许可声明
├── README.md                   本文件
└── 修改清单.md                  相对上游的完整改动记录
```

## 构建

### 环境要求

- JDK 21
- Android SDK：Platform 37（compileSdk 37）、Build-Tools 36.0.0
- Gradle 9.6.1（随 Wrapper 提供，首次构建需联网下载依赖）

### 步骤

```bash
# 1. 指定 SDK 路径（二选一）
export ANDROID_HOME=/path/to/Android/Sdk
# 或在根目录创建 local.properties：sdk.dir=/path/to/Android/Sdk

# 2. 构建 Release APK
./gradlew :app:assembleRelease

# 产物：app/build/outputs/apk/release/app-release.apk
```

也可以直接执行 `./build.sh`，脚本会读取环境变量并调用 Gradle。

### 签名

Release 构建默认按以下优先级选择签名：

1. 环境变量 `ANDROID_KEYSTORE_PATH`、`ANDROID_KEYSTORE_PASSWORD`、`ANDROID_KEY_ALIAS`、`ANDROID_KEY_PASSWORD` 全部非空时使用该密钥库；
2. 否则回退到 `~/.android/debug.keystore`（仅用于本地调试）。

```bash
export ANDROID_KEYSTORE_PATH=/path/to/your.jks
export ANDROID_KEYSTORE_PASSWORD=your-store-password
export ANDROID_KEY_ALIAS=your-alias
export ANDROID_KEY_PASSWORD=your-key-password
./gradlew :app:assembleRelease
```

`EXPECTED_SIGNATURE_SHA256` 用于运行时签名校验；本项目的本地模式下完整性校验已关闭（见 `core/platform/.../AppIntegrityGuard.kt`），自签名构建可直接安装运行。

## 许可证

本项目按 **GNU General Public License v3.0 or later** 发布，完整条款见 [LICENSE](LICENSE)。

- 原始项目版权：Copyright © 2026 LastStudio（Fuck ETS100 / Fe）
- 本项目修改：Copyright © 2026 Tim

第三方依赖与其许可证见 [NOTICE](NOTICE)。仓库中的预编译原生库（`app/src/main/jniLibs/`）属于第三方二进制，不在本项目的 GPL 授权范围内。
