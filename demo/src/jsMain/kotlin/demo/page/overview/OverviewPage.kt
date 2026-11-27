package demo.page.overview

import demo.API_URL
import demo.DOCS_URL
import demo.SOURCE_URL
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.page.opensInNewTab
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.element.unaryPlus
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import web.html.HtmlTagName

/**
 * Landing page: what the library wraps, how it is consumed, where the reference lives.
 */
internal class OverviewPage : DemoPage() {

    init {
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = DOCS_URL; opensInNewTab() }) { textContent = it.docsLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = API_URL; opensInNewTab() }) { textContent = it.apiLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SOURCE_URL; opensInNewTab() }) { textContent = it.sourceLink })

        val purpose = SectionBlock.NAME { show() }
        overviewTexts.bind(purpose.heading) { textContent = it.purposeHeading }
        val bullets = HtmlTagName.ul {
            List(3) { index -> overviewTexts.bind(+HtmlTagName.li()) { textContent = it.bullets.getOrNull(index).orEmpty() } }
        }
        purpose.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.body }, bullets)

        val xml = SectionBlock.NAME { show() }
        overviewTexts.bind(xml.heading) { textContent = it.xmlHeading }
        xml.body.append(
            overviewTexts.bind(HtmlTagName.p()) { textContent = it.xmlBody },
            Row.NAME { add(HtmlTagName.code { ink(); textContent = "modeler.saveXML(saveXMLOptions { format = true })" }) },
        )

        val next = SectionBlock.NAME { show() }
        overviewTexts.bind(next.heading) { textContent = it.nextHeading }
        next.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.nextBody })

        body.append(purpose.root, xml.root, next.root)
        overviewTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
        }
    }

    companion object : OverviewPageDefaultReference() {

        private val overviewEnglish: OverviewTexts = OverviewTexts(
            i18nLang = Langs.EN,
            title = "Overview",
            summary = "A Kotlin/JS wrapper for bpmn-js: a BPMN 2.0 modeler with typed options, typed results " +
                "and a checked service accessor.",
            docsLink = "Documentation",
            sourceLink = "Source repository",
            apiLink = "API reference",
            purposeHeading = "What it wraps",
            body = "bpmn-js is a modeler built on diagram-js: it owns the process, draws it, and hands you the " +
                "document as XML. In JavaScript the options object, the save options and the results are " +
                "untyped literals; the wrapper declares them, so `baseViewerOptions { container = … }` is " +
                "checked, `saveXMLOptions { format = true }` returns `xml: String?`, and `modeler.get(\"…\")` " +
                "is the only place a name is still a string.",
            bullets = listOf(
                "bpmnModeler(baseViewerOptions { container = BpmnContainer(host) }) — one modeler over one host.",
                "modeler.importXML(xml) / saveXML(saveXMLOptions { format = true }) — the document in and out.",
                "modeler.createDiagram() — an empty diagram, ready to edit.",
            ),
            xmlHeading = "The document is XML",
            xmlBody = "The model is the file: everything the modeler does ends up in the BPMN 2.0 XML, so " +
                "storing or diffing a diagram is a matter of keeping that text. The demo exports it into a " +
                "panel under the canvas.",
            nextHeading = "Reading order",
            nextBody = "The overview, then the modeler: drag elements from the palette, edit them with the " +
                "context pad, and export the document.",
        )
        private val overviewChinese: OverviewTexts = OverviewTexts(
            i18nLang = Langs.ZH_HANS,
            title = "概览",
            summary = "bpmn-js 的 Kotlin/JS 封装：BPMN 2.0 建模器，选项有类型、结果有类型，服务访问器也被检查。",
            docsLink = "使用文档",
            sourceLink = "源码仓库",
            apiLink = "API 文档",
            purposeHeading = "它封装了什么",
            body = "bpmn-js 是架在 diagram-js 上的建模器：它持有流程、把流程画出来，并交给你一份 XML 文档。在 " +
                "JavaScript 里选项对象、保存选项和结果都是无类型字面量；封装把它们声明出来：" +
                "`baseViewerOptions { container = … }` 会被检查，`saveXMLOptions { format = true }` 返回 " +
                "`xml: String?`，`modeler.get(\"…\")` 是唯一还按字符串取服务的地方。",
            bullets = listOf(
                "bpmnModeler(baseViewerOptions { container = BpmnContainer(host) }) —— 一个宿主上的一个建模器。",
                "modeler.importXML(xml) / saveXML(saveXMLOptions { format = true }) —— 文档进、文档出。",
                "modeler.createDiagram() —— 一张空白图，可以直接编辑。",
            ),
            xmlHeading = "文档就是 XML",
            xmlBody = "模型就是文件：建模器做的一切最终都落在 BPMN 2.0 的 XML 里，所以存盘或比对一张图，就是留住那段文本。" +
                "demo 把它导出到画布下面的面板里。",
            nextHeading = "建议顺序",
            nextBody = "先看概览，再看建模器：从调色板拖入元素、用上下文菜单编辑，然后导出文档。",
        )
        private val overviewTexts: Translations<OverviewTexts> = Translations(overviewEnglish, overviewChinese)
    }
}
