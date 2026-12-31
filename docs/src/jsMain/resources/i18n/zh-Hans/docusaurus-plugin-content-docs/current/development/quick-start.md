---
sidebar_position: 1
title: 构建与测试
---

# 构建与测试

这一页面向修改 `ktjs-bpmn` 仓库本身的人。只使用这个包的读者不需要了解这里的构建流程。

## 环境要求

- JDK 21 或更新；Gradle wrapper 已提交（9.4.1）。
- Node 与 npm 由 Kotlin Gradle 插件自动下载，`kotlin.js.yarn=false` 让包管理器保持 npm。
- 第一次跑浏览器测试时由 Playwright 下载 Chromium。

## 构建与测试

```bash
./gradlew build                     # 编译、Detekt、浏览器测试
./gradlew :ktjs-bpmn:jsBrowserTest  # 只跑 wrapper 的 Chromium 测试
./gradlew :demo:e2eTest             # 用 Playwright 驱动 demo 页面
./gradlew :docs:docusaurusStart     # 文档开发服务器
./gradlew pagesSite                 # 文档在 /，demo 在 /demo/，Dokka 在 /api/
```

`build` 不跑 demo 的端到端测试，也不组装 Pages 站点：两者需要浏览器，在 CI 里是单独的步骤。

## 目录与流程

- `ktjs-bpmn/`：发布的 wrapper 模块与浏览器测试。
- `demo/`：发布在 `/demo/` 的演示页。
- `docs/`：文档站；页面在 `resources/docs/{user-guide,development}`，译文在 `i18n/zh-Hans/`。
- `docs/development/coverage.md` 与 `technical-decisions.md` 记录上游覆盖清单与建模决策。
- 发布走 `.github/workflows/release.yml`（手动 `workflow_dispatch`，`release-1` 起），归档注册到共享的 Maven Central hub。
- 新增或升级 npm 依赖后，在官方源下跑 `./gradlew kotlinUpgradePackageLock` 刷新并提交锁文件。
