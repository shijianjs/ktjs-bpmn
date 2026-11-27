package demo.page.modeler

import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class ModelerTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val canvasHeading: String,
    val xmlHeading: String,
    val statusPrefix: String,
    val hint: String,
    val emptyXml: String,
    /** The button labels, in the order of [ACTIONS]. */
    val labels: List<String>,
    /** The sample diagram's own texts: start event, two tasks, end event. */
    val sampleTexts: List<String>,
) : Localized
