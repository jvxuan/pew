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
        ),
        "ptBR" to mapOf(
            "life" to "Vida", "family" to "Família", "work" to "Trabalho",
            "finance" to "Finanças", "personal" to "Pessoal", "company" to "Empresa"
        ),
        "ru" to mapOf(
            "life" to "Жизнь", "family" to "Семья", "work" to "Работа",
            "finance" to "Финансы", "personal" to "Личное", "company" to "Компания"
        ),
        "it" to mapOf(
            "life" to "Vita", "family" to "Famiglia", "work" to "Lavoro",
            "finance" to "Finanze", "personal" to "Personale", "company" to "Azienda"
        ),
        "id" to mapOf(
            "life" to "Kehidupan", "family" to "Keluarga", "work" to "Pekerjaan",
            "finance" to "Keuangan", "personal" to "Pribadi", "company" to "Perusahaan"
        ),
        "vi" to mapOf(
            "life" to "Cuộc sống", "family" to "Gia đình", "work" to "Công việc",
            "finance" to "Tài chính", "personal" to "Cá nhân", "company" to "Công ty"
        ),
        "th" to mapOf(
            "life" to "ชีวิต", "family" to "ครอบครัว", "work" to "งาน",
            "finance" to "การเงิน", "personal" to "ส่วนตัว", "company" to "บริษัท"
        ),
        "ms" to mapOf(
            "life" to "Hidup", "family" to "Keluarga", "work" to "Kerja",
            "finance" to "Kewangan", "personal" to "Peribadi", "company" to "Syarikat"
        ),
        "hi" to mapOf(
            "life" to "जीवन", "family" to "परिवार", "work" to "काम",
            "finance" to "वित्त", "personal" to "व्यक्तिगत", "company" to "कंपनी"
        ),
        "bn" to mapOf(
            "life" to "জীবন", "family" to "পরিবার", "work" to "কাজ",
            "finance" to "অর্থ", "personal" to "ব্যক্তিগত", "company" to "কোম্পানি"
        ),
        "ur" to mapOf(
            "life" to "زندگی", "family" to "خاندان", "work" to "کام",
            "finance" to "مالیات", "personal" to "ذاتی", "company" to "کمپنی"
        ),
        "ar" to mapOf(
            "life" to "الحياة", "family" to "العائلة", "work" to "العمل",
            "finance" to "المالية", "personal" to "شخصي", "company" to "شركة"
        ),
        "tr" to mapOf(
            "life" to "Yaşam", "family" to "Aile", "work" to "İş",
            "finance" to "Finans", "personal" to "Kişisel", "company" to "Şirket"
        ),
        "nl" to mapOf(
            "life" to "Leven", "family" to "Gezin", "work" to "Werk",
            "finance" to "Financiën", "personal" to "Persoonlijk", "company" to "Bedrijf"
        ),
        "pl" to mapOf(
            "life" to "Życie", "family" to "Rodzina", "work" to "Praca",
            "finance" to "Finanse", "personal" to "Osobiste", "company" to "Firma"
        ),
        "sv" to mapOf(
            "life" to "Liv", "family" to "Familj", "work" to "Arbete",
            "finance" to "Ekonomi", "personal" to "Privat", "company" to "Företag"
        ),
        "uk" to mapOf(
            "life" to "Життя", "family" to "Родина", "work" to "Робота",
            "finance" to "Фінанси", "personal" to "Особисте", "company" to "Компанія"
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
            "ru" -> return "ru"
            "it" -> return "it"
            "id", "in" -> return "id"
            "vi" -> return "vi"
            "th" -> return "th"
            "ms" -> return "ms"
            "hi" -> return "hi"
            "bn" -> return "bn"
            "ur" -> return "ur"
            "ar" -> return "ar"
            "tr" -> return "tr"
            "nl" -> return "nl"
            "pl" -> return "pl"
            "sv" -> return "sv"
            "uk" -> return "uk"
            "pt" -> return "ptBR"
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
