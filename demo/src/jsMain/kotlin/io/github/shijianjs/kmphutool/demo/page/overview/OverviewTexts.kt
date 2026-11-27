package io.github.shijianjs.kmphutool.demo.page.overview

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class OverviewTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val docsLink: String,
    val sourceLink: String,
    val apiLink: String,
    val purposeHeading: String,
    val body: String,
    val bullets: List<String>,
    val pagesHeading: String,
    val pagesBody: String,
    val platformsHeading: String,
    val platformsBody: String,
) : Localized
