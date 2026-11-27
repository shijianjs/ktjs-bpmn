package demo

import io.github.shijianjs.ktjs.dom.attribute.Attribute
import io.github.shijianjs.ktjs.dom.attribute.dataBooleanAttribute
import io.github.shijianjs.ktjs.dom.attribute.dataIntAttribute
import web.html.HTMLElement

/**
 * The `data-*` hooks this demo writes, each declared once.
 *
 * A `dataset["name"]` call site spells the name again, where a typo compiles and silently
 * selects nothing. Here the name exists once and the call site is a typed assignment.
 */

/** How many elements the BPMN model holds. */
val HTMLElement.dataElementsAttr: Attribute<Int>
    get() = dataIntAttribute("elements")

/** Marks the element holding the BPMN xml. */
val HTMLElement.dataXmlAttr: Attribute<Boolean>
    get() = dataBooleanAttribute("xml")
