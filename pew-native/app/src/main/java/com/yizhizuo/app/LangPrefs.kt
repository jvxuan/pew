package com.yizhizuo.app

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/** 应用内语言偏好：缓存当前选择，供 attachBaseContext 同步读取；切换后写 DataStore 并刷新缓存。 */
object LangPrefs {

    const val KEY_SYSTEM = "system"
    const val KEY_ZH = "zh"
    const val KEY_ZH_TW = "zhTW"
    const val KEY_EN = "en"
    const val KEY_JA = "ja"
    const val KEY_KO = "ko"
    const val KEY_ES = "es"
    const val KEY_FR = "fr"
    const val KEY_DE = "de"
    const val KEY_PT_BR = "ptBR"
    const val KEY_RU = "ru"
    const val KEY_IT = "it"
    const val KEY_ID = "id"
    const val KEY_VI = "vi"
    const val KEY_TH = "th"
    const val KEY_MS = "ms"
    const val KEY_HI = "hi"
    const val KEY_BN = "bn"
    const val KEY_UR = "ur"
    const val KEY_AR = "ar"
    const val KEY_TR = "tr"
    const val KEY_NL = "nl"
    const val KEY_PL = "pl"
    const val KEY_SV = "sv"
    const val KEY_UK = "uk"

    /** 选择器顺序：系统 + 各显式语言（阿拉伯语/乌尔都语为 RTL，暂不在选择列表提供）。 */
    val PICKER_KEYS = listOf(
        KEY_SYSTEM, KEY_ZH, KEY_ZH_TW, KEY_EN, KEY_JA, KEY_KO, KEY_ES, KEY_FR, KEY_DE,
        KEY_PT_BR, KEY_RU, KEY_IT, KEY_ID, KEY_VI, KEY_TH, KEY_MS, KEY_HI, KEY_BN,
        KEY_TR, KEY_NL, KEY_PL, KEY_SV, KEY_UK
    )

    @Volatile
    var current: String = KEY_SYSTEM

    fun localeFor(lang: String): Locale = when (lang) {
        KEY_ZH -> Locale("zh")
        KEY_ZH_TW -> Locale("zh", "TW")
        KEY_EN -> Locale("en")
        KEY_JA -> Locale("ja")
        KEY_KO -> Locale("ko")
        KEY_ES -> Locale("es")
        KEY_FR -> Locale("fr")
        KEY_DE -> Locale("de")
        KEY_PT_BR -> Locale("pt", "BR")
        KEY_RU -> Locale("ru")
        KEY_IT -> Locale("it")
        KEY_ID -> Locale("in")
        KEY_VI -> Locale("vi")
        KEY_TH -> Locale("th")
        KEY_MS -> Locale("ms")
        KEY_HI -> Locale("hi")
        KEY_BN -> Locale("bn")
        KEY_UR -> Locale("ur")
        KEY_AR -> Locale("ar")
        KEY_TR -> Locale("tr")
        KEY_NL -> Locale("nl")
        KEY_PL -> Locale("pl")
        KEY_SV -> Locale("sv")
        KEY_UK -> Locale("uk")
        else -> Locale.getDefault()
    }

    /** 未显式选择（system）时，按系统语言归一到具体语言键，保证语言按钮有选中态。 */
    fun defaultBySystem(): String {
        val loc = Locale.getDefault()
        return when (loc.language) {
            "en" -> KEY_EN
            "zh" -> if (loc.country == "TW" || loc.country == "HK" || loc.country == "MO") KEY_ZH_TW else KEY_ZH
            "ja" -> KEY_JA
            "ko" -> KEY_KO
            "es" -> KEY_ES
            "fr" -> KEY_FR
            "de" -> KEY_DE
            "pt" -> KEY_PT_BR
            "ru" -> KEY_RU
            "it" -> KEY_IT
            "id", "in" -> KEY_ID
            "vi" -> KEY_VI
            "th" -> KEY_TH
            "ms" -> KEY_MS
            "hi" -> KEY_HI
            "bn" -> KEY_BN
            "tr" -> KEY_TR
            "nl" -> KEY_NL
            "pl" -> KEY_PL
            "sv" -> KEY_SV
            "uk" -> KEY_UK
            else -> KEY_ZH
        }
    }

    /** 语言键对应的显示名资源（母语名在各语言资源内自身语言书写）。 */
    fun labelRes(key: String): Int = when (key) {
        KEY_SYSTEM -> R.string.lang_system
        KEY_ZH -> R.string.lang_zh
        KEY_ZH_TW -> R.string.lang_zh_tw
        KEY_EN -> R.string.lang_en
        KEY_JA -> R.string.lang_ja
        KEY_KO -> R.string.lang_ko
        KEY_ES -> R.string.lang_es
        KEY_FR -> R.string.lang_fr
        KEY_DE -> R.string.lang_de
        KEY_PT_BR -> R.string.lang_pt
        KEY_RU -> R.string.lang_ru
        KEY_IT -> R.string.lang_it
        KEY_ID -> R.string.lang_id
        KEY_VI -> R.string.lang_vi
        KEY_TH -> R.string.lang_th
        KEY_MS -> R.string.lang_ms
        KEY_HI -> R.string.lang_hi
        KEY_BN -> R.string.lang_bn
        KEY_UR -> R.string.lang_ur
        KEY_AR -> R.string.lang_ar
        KEY_TR -> R.string.lang_tr
        KEY_NL -> R.string.lang_nl
        KEY_PL -> R.string.lang_pl
        KEY_SV -> R.string.lang_sv
        KEY_UK -> R.string.lang_uk
        else -> R.string.lang_system
    }

    /** 各语言的母语名（固定书写，不随界面语言翻译）。 */
    private val NATIVE = mapOf(
        KEY_ZH to "简体中文",
        KEY_ZH_TW to "繁體中文",
        KEY_EN to "English",
        KEY_JA to "日本語",
        KEY_KO to "한국어",
        KEY_ES to "Español",
        KEY_FR to "Français",
        KEY_DE to "Deutsch",
        KEY_PT_BR to "Português (Brasil)",
        KEY_RU to "Русский",
        KEY_IT to "Italiano",
        KEY_ID to "Bahasa Indonesia",
        KEY_VI to "Tiếng Việt",
        KEY_TH to "ไทย",
        KEY_MS to "Bahasa Melayu",
        KEY_HI to "हिन्दी",
        KEY_BN to "বাংলা",
        KEY_UR to "اردو",
        KEY_AR to "العربية",
        KEY_TR to "Türkçe",
        KEY_NL to "Nederlands",
        KEY_PL to "Polski",
        KEY_SV to "Svenska",
        KEY_UK to "Українська"
    )

    /** 选择器显示名：语言项固定用母语名，仅“跟随系统”随界面语言显示。 */
    fun label(context: Context, key: String): String =
        if (key == KEY_SYSTEM) context.getString(labelRes(key))
        else NATIVE[key] ?: context.getString(labelRes(key))

    /** 按当前偏好生成配置后的 Context 包装。 */
    fun wrap(base: Context): Context {
        val locale = localeFor(current)
        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)
        return base.createConfigurationContext(config)
    }
}
