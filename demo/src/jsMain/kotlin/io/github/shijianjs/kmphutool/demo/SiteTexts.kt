package io.github.shijianjs.kmphutool.demo

import io.github.shijianjs.ktjs.demo.i18n.SiteTexts as Copy
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations

/**
 * Every string the layout and the navigation show, one copy per language.
 *
 * One object per language, declared once in [translations]; adding a language is one more entry there
 * plus one in `LanguageState.languages`. Group and route ids come from [SiteMenu], so a menu label and
 * a heading cannot drift apart.
 */
internal object SiteTexts {

    private val englishSite: Copy = Copy(
        i18nLang = Langs.EN,
        siteTitle = "kmp-hutool",
        langLabel = "English",
        languageLabel = "Language",
        themeLabel = "Theme",
        docsLabel = "Docs",
        siteDocsLabel = "Documentation",
        apiLabel = "API reference",
        sourceLabel = "GitHub",
        lightLabel = "Light",
        darkLabel = "Dark",
        systemLabel = "Follow browser",
        groupTitles = mapOf(
            SiteMenu.Groups.START to "Getting started",
            SiteMenu.Groups.TEXT to "Text, numbers, collections",
            SiteMenu.Groups.DATA to "Encodings and dates",
            SiteMenu.Groups.CHINA to "China helpers",
            SiteMenu.Groups.CRYPTO to "Hashes and signing",
        ),
        pageTitles = mapOf(
            SiteMenu.Pages.OVERVIEW to "Overview",
            SiteMenu.Pages.TEXT to "Strings",
            SiteMenu.Pages.NUMBER to "Numbers",
            SiteMenu.Pages.COLLECTION to "Collections",
            SiteMenu.Pages.ENCODING to "Codes and identifiers",
            SiteMenu.Pages.DATES to "Dates and money",
            SiteMenu.Pages.CHINA to "China-specific helpers",
            SiteMenu.Pages.HASHES to "Hashes and signing",
        ),
    )

    private val chineseSite: Copy = Copy(
        i18nLang = Langs.ZH_HANS,
        siteTitle = "kmp-hutool",
        langLabel = "中文",
        languageLabel = "语言",
        themeLabel = "外观",
        docsLabel = "文档",
        siteDocsLabel = "使用文档",
        apiLabel = "API 文档",
        sourceLabel = "GitHub 仓库",
        lightLabel = "亮色",
        darkLabel = "暗色",
        systemLabel = "跟随浏览器",
        groupTitles = mapOf(
            SiteMenu.Groups.START to "开始",
            SiteMenu.Groups.TEXT to "文本、数字、集合",
            SiteMenu.Groups.DATA to "编码与日期",
            SiteMenu.Groups.CHINA to "中文工具",
            SiteMenu.Groups.CRYPTO to "摘要与签名",
        ),
        pageTitles = mapOf(
            SiteMenu.Pages.OVERVIEW to "概览",
            SiteMenu.Pages.TEXT to "字符串",
            SiteMenu.Pages.NUMBER to "数字",
            SiteMenu.Pages.COLLECTION to "集合",
            SiteMenu.Pages.ENCODING to "编码与标识",
            SiteMenu.Pages.DATES to "日期与金额",
            SiteMenu.Pages.CHINA to "中文相关工具",
            SiteMenu.Pages.HASHES to "摘要与签名",
        ),
    )

    /** The layout's strings, one entry per registered language. */
    val translations: Translations<Copy> = Translations(englishSite, chineseSite)
}
