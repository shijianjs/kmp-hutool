package io.github.shijianjs.kmphutool.demo

import io.github.shijianjs.kmphutool.demo.page.china.ChinaPage
import io.github.shijianjs.kmphutool.demo.page.collection.CollectionPage
import io.github.shijianjs.kmphutool.demo.page.dates.DatesPage
import io.github.shijianjs.kmphutool.demo.page.encoding.EncodingPage
import io.github.shijianjs.kmphutool.demo.page.hashes.HashesPage
import io.github.shijianjs.kmphutool.demo.page.number.NumberPage
import io.github.shijianjs.kmphutool.demo.page.overview.OverviewPage
import io.github.shijianjs.kmphutool.demo.page.text.TextPage
import io.github.shijianjs.ktjs.demo.nav.DemoMenu
import io.github.shijianjs.ktjs.demo.nav.Entry
import io.github.shijianjs.ktjs.demo.nav.Group
import io.github.shijianjs.ktjs.dom.element.invoke

/**
 * The site: one entry per page, and one page per family of utilities — plus where it is published.
 *
 * Adding a page means adding one entry here and its titles in `SiteTexts`; a route id is written once,
 * in [Pages], and both the menu and the copy tables read it from there.
 */
internal object SiteMenu {

    /** The upstream Hutool release this port follows; the navbar shows it under the site name. */
    const val VERSION: String = "5.8.48"

    /** The documentation site. */
    const val DOCS_URL: String = "https://shijianjs.github.io/kmp-hutool/"

    /** Dokka reference assembled by pagesSite next to the demo. */
    const val API_URL: String = "https://shijianjs.github.io/kmp-hutool/api/"

    /** Source repository, linked from the navbar's link menu. */
    const val SOURCE_URL: String = "https://github.com/shijianjs/kmp-hutool"

    /** The drawer's groups; ids are also the keys of `SiteTexts.groupTitles`. */
    object Groups {
        const val START: String = "start"
        const val TEXT: String = "text"
        const val DATA: String = "data"
        const val CHINA: String = "china"
        const val CRYPTO: String = "crypto"
    }

    /** The routes; ids are also the keys of `SiteTexts.pageTitles`. */
    object Pages {
        const val OVERVIEW: String = "overview"
        const val TEXT: String = "text"
        const val NUMBER: String = "number"
        const val COLLECTION: String = "collection"
        const val ENCODING: String = "encoding"
        const val DATES: String = "dates"
        const val CHINA: String = "china"
        const val HASHES: String = "hashes"
    }

    /**
     * One `Group` instance per group, shared by every entry in it: `DemoMenu` groups entries by the
     * identity of their `Group`, so a second equal-looking instance would show up as another section.
     */
    private val start: Group = Group(Groups.START, "lucide:sparkles")

    private val text: Group = Group(Groups.TEXT, "lucide:type")

    private val data: Group = Group(Groups.DATA, "lucide:database")

    private val china: Group = Group(Groups.CHINA, "lucide:id-card")

    private val crypto: Group = Group(Groups.CRYPTO, "lucide:shield-check")

    val menu: DemoMenu = DemoMenu(
        listOf(
            Entry(Pages.OVERVIEW, start) { OverviewPage.NAME() },
            Entry(Pages.TEXT, text) { TextPage.NAME() },
            Entry(Pages.NUMBER, text) { NumberPage.NAME() },
            Entry(Pages.COLLECTION, text) { CollectionPage.NAME() },
            Entry(Pages.ENCODING, data) { EncodingPage.NAME() },
            Entry(Pages.DATES, data) { DatesPage.NAME() },
            Entry(Pages.CHINA, china) { ChinaPage.NAME() },
            Entry(Pages.HASHES, crypto) { HashesPage.NAME() },
        ),
    )
}
