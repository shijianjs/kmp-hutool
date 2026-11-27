package io.github.shijianjs.kmphutool.demo.page

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Everything a results page shows, in one language. */
class ResultTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val sections: List<ResultSection>,
) : Localized
