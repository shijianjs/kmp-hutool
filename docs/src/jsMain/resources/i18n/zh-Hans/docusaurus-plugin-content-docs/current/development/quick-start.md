---
sidebar_position: 1
title: 从源码构建
---

# 从源码构建

这一页面向修改 `kmp-hutool` 仓库本身的人。只使用这个库的读者不需要了解这些构建与测试流程。

## 环境要求

- JDK 21 或更新；Gradle wrapper 已提交（9.4.1）。
- Node/npm 由 Kotlin Gradle 插件下载，`kotlin.js.yarn=false` 保持 npm 作为包管理器。
- Python 3 用于覆盖率脚本；本地 Maven/npm 镜像放 `~/.gradle/init.d` 与 `~/.npmrc`，不要提交。

## 构建与测试

```bash
./gradlew :kmp-hutool-core:jvmTest   # JVM 单元测试
./gradlew :kmp-hutool-core:jsTest    # 同一套测试在 Node.js 上跑
./gradlew :kmp-hutool-core:allTests  # 当前宿主能跑的全部测试
./gradlew :docs:docusaurusBuild      # 文档站
./gradlew :demo:jsBrowserDistribution # 演示页
./gradlew pagesSite                  # 文档 + 演示 + API
```

`build` 会编译全部目标（JVM、JS、Wasm 与所有 Kotlin/Native klib）并运行当前宿主可执行的测试；非宿主原生测试由构建脚本禁用，CI 分 Linux / Windows / macOS 三个任务各跑自己的套件。

## 覆盖率与文档

```bash
python scripts/hutool_coverage.py    # 刷新覆盖率报告与站点页面
python scripts/hutool_inventory.py   # 刷新上游类清单
```

`scripts/hutool_coverage.py` 生成仓库根的 `docs/development/coverage.md` 与本站 `development/coverage.md`。修改类后先跑 `jvmTest` / `jsTest` / `wasmJsTest` 再刷新覆盖率。更多背景见[设计](design.md)与[覆盖率](coverage.md)。

## 锁文件与发布

刷新锁文件前先切到官方源：

```bash
$env:npm_config_registry = 'https://registry.npmjs.org/'
./gradlew --stop
./gradlew kotlinUpgradePackageLock kotlinWasmUpgradePackageLock
```

发布走 `.github/workflows/release.yml`（版本在 `gradle.properties` 的 `kmp-hutool.version`），归档注册到共享的 Maven Central hub。
