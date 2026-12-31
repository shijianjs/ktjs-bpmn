# ktjs-bpmn（模块）

[`bpmn-js`](https://www.npmjs.com/package/bpmn-js) 18.33.1 的 Kotlin/JS 封装 —— BPMN 2.0 查看器与建模器。

一个 npm 包、一个 Gradle 模块、一个 Kotlin 包（`io.github.shijianjs.ktjs.bpmn`），选项、结果类型与模型助手放在 `core` 子包。

## 安装

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-bpmn:18.33.1-kt.1")
}
```

页面还需要 npm 包里自带的样式与图标字体（`bpmn-js/dist/assets/{diagram-js.css,bpmn-js.css,bpmn-font/}`）。demo 通过 Gradle 的 `Copy` 任务从 `node_modules` 复制，而不是从 CDN 加载。

## 用法

```kotlin
import io.github.shijianjs.ktjs.bpmn.bpmnModeler
import io.github.shijianjs.ktjs.bpmn.core.BpmnContainer
import io.github.shijianjs.ktjs.bpmn.core.BpmnEvents
import io.github.shijianjs.ktjs.bpmn.core.baseViewerOptions
import io.github.shijianjs.ktjs.bpmn.core.saveXMLOptions

val modeler = bpmnModeler(baseViewerOptions { container = BpmnContainer(host) })

val listener = modeler.on(BpmnEvents.ImportDone) { println(modeler.getDefinitions().type) }

modeler.importXML(xml).then {
    modeler.saveXML(saveXMLOptions { format = true }).then { saved -> println(saved.xml) }
    Unit
}
```

- 通过 `on` 注册的监听器不向库返回任何值。bpmn-js 把任何非 `undefined` 的返回值读成「取消默认行为」，而 Kotlin 的
  `Unit` 返回值会破坏导入（查看器随后报 `no diagram to display`）。需要显式回答时用 `onGuarded`。
- `on` 返回 `BpmnListener`，用 `listener.remove()` 注销；`off(event)` 会移除该事件的全部监听器，与上游一致。
- `BpmnViewer` / `BpmnNavigatedViewer` / `BpmnModeler` 共享 `BpmnBaseViewer`，`importXML`、`saveXML`、`saveSVG`、
  `attachTo`、`get`、`clear`、`destroy` 等都在这里。
- 服务按名字获取：`modeler.service<JsAny>("canvas")`。

## 构建与测试

```bash
./gradlew :ktjs-bpmn:jsBrowserTest   # Chromium：渲染真实图形、XML 往返
./gradlew :demo:e2eTest              # Playwright 驱动演示页
```

新增或升级 npm 依赖后，用官方源刷新共享锁文件（锁文件已提交，CI 没有镜像）：

```bash
./gradlew --stop
$env:npm_config_registry='https://registry.npmjs.org'
./gradlew kotlinUpgradePackageLock
```

## 许可证

MIT，与上游 `bpmn-js` 相同（Copyright (c) 2014-present Camunda Services GmbH）。
