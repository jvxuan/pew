package com.yizhizuo.app

import android.content.Context
import java.util.Locale

/** 标配分类 ID -> 多语显示名；自定义分类（非标配 ID）原样返回。 */
object CatLabels {

    private val LABELS = mapOf(
        "zh" to mapOf(
            "life" to "生活", "family" to "家庭", "work" to "工作",
            "finance" to "理财", "personal" to "个人", "company" to "公司"
        ),
        "zhTW" to mapOf(
            "life" to "生活", "family" to "家庭", "work" to "工作",
            "finance" to "理財", "personal" to "個人", "company" to "公司"
        ),
        "en" to mapOf(
            "life" to "Life", "family" to "Family", "work" to "Work",
            "finance" to "Finance", "personal" to "Personal", "company" to "Company"
        ),
        "ja" to mapOf(
            "life" to "生活", "family" to "家庭", "work" to "仕事",
            "finance" to "家計", "personal" to "個人", "company" to "会社"
        ),
        "ko" to mapOf(
            "life" to "생활", "family" to "가족", "work" to "업무",
            "finance" to "재테크", "personal" to "개인", "company" to "회사"
        ),
        "es" to mapOf(
            "life" to "Vida", "family" to "Familia", "work" to "Trabajo",
            "finance" to "Finanzas", "personal" to "Personal", "company" to "Empresa"
        ),
        "fr" to mapOf(
            "life" to "Vie", "family" to "Famille", "work" to "Travail",
            "finance" to "Finances", "personal" to "Personnel", "company" to "Entreprise"
        ),
        "de" to mapOf(
            "life" to "Leben", "family" to "Familie", "work" to "Arbeit",
            "finance" to "Finanzen", "personal" to "Privat", "company" to "Firma"
        )
    )

    private fun langKey(context: Context): String {
        val locale: Locale = context.resources.configuration.locale
        when (locale.language) {
            "en" -> return "en"
            "ja" -> return "ja"
            "ko" -> return "ko"
            "es" -> return "es"
            "fr" -> return "fr"
            "de" -> return "de"
        }
        val country = locale.country?.uppercase() ?: ""
        val script = locale.script?.lowercase() ?: ""
        return if (country == "TW" || country == "HK" || country == "MO" || script == "hant") "zhTW" else "zh"
    }

    fun label(context: Context, category: String?): String {
        if (category.isNullOrBlank()) return context.getString(R.string.cat_uncat)
        val map = LABELS[langKey(context)] ?: LABELS["zh"]!!
        return map[category] ?: category
    }
}
