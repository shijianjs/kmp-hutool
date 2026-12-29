package io.github.shijianjs.kmphutool.demo.page

import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.page.ExampleBox
import io.github.shijianjs.ktjs.demo.page.Grid
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Translations
import web.html.HtmlTagName

/**
 * One call and its result: the expression on the left, what kmp-hutool-core returned on the right.
 *
 * Neither side is translated — a call reads the same in every language, and a value derived from it
 * (a hash, a formatted number) is data, not copy.
 */
/**
 * Base class of the pages that are nothing but computed results.
 *
 * Eight pages of this site differ only in which family of calls they run, so they share this
 * renderer: one section per family, one card per call. A subclass is a page element of its own
 * (`<hutool-china-page>` and so on) and hands its table in from `init` through [render] — the class
 * that owns the route is the class that owns the DOM, the shared part is only how the results are
 * laid out.
 *
 * The values are computed once, when the page is built (they are deterministic). The title, the
 * summary and every heading are registered on the page's own table, so a language switch rewrites
 * those nodes in place and the cards are left alone — which is also why switching languages never
 * re-runs a call.
 */
internal open class ResultPage : DemoPage() {

    /** Fills this page from [translations]: title, summary and one section per family of calls. */
    protected fun render(translations: Translations<ResultTexts>) {
        body.replaceChildren()
        translations.bind(this) { copy ->
            setTitle(copy.title)
            setSummary(copy.summary)
        }

        translations.current.sections.forEachIndexed { index, section ->
            val block = SectionBlock.NAME { show(section.title, section.hint) }
            translations.bind(block.heading) { textContent = it.sections[index].title }
            translations.bind(block.hint) { textContent = it.sections[index].hint }
            // One card per call, laid out by the grid: a call and its value are two lines of the same
            // box, so the eye reads pairs instead of two columns that happen to line up.
            val cards = section.rows.map { entry ->
                ExampleBox.NAME {
                    add(HtmlTagName.code { ink(); textContent = entry.call }, HtmlTagName.p { textContent = entry.value })
                }
            }
            block.body.append(Grid.NAME { show(240); add(*cards.toTypedArray()) })
            body.append(block.root)
        }
    }
}
