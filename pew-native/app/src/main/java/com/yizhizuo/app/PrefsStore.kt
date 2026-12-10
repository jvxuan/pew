package com.yizhizuo.app

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import java.util.UUID

private val Context.dataStore by preferencesDataStore("pew_prefs")
private val DS_LANG_KEY = stringPreferencesKey("app_lang")
private val NAV_ORDER_KEY = stringPreferencesKey("nav_order")
private val CONSENT_KEY = stringPreferencesKey("consent")
private val ANALYTICS_KEY = stringPreferencesKey("analytics")
private val DID_KEY = stringPreferencesKey("analytics_did")
private val INSTALLED_KEY = stringPreferencesKey("installed")

/** 语言偏好需在 attachBaseContext 同步读取，独立走 SharedPreferences，避免 DataStore 异步时序导致界面语言不生效。 */
private const val LANG_SP = "pew_lang"
private const val LANG_KEY = "app_lang"
private val Context.langSp get() = getSharedPreferences(LANG_SP, Context.MODE_PRIVATE)

fun loadLangSync(context: Context): String {
    val saved = context.langSp.getString(LANG_KEY, null)
    return if (saved == null || saved == LangPrefs.KEY_SYSTEM) LangPrefs.defaultBySystem() else saved
}

fun saveLangSync(context: Context, lang: String) {
    context.langSp.edit().putString(LANG_KEY, lang).apply()
}

object PrefsStore {

    const val DEFAULT_NAV_ORDER = "todo,note,work"

    suspend fun saveLang(context: Context, lang: String) = saveLangSync(context, lang)

    suspend fun loadLang(context: Context): String = loadLangSync(context)

    /** 首次升级：把旧 DataStore 里的语言偏好迁到 SP。 */
    suspend fun migrateLangIfNeeded(context: Context) {
        if (context.langSp.contains(LANG_KEY)) return
        val dsLang = context.dataStore.data.first()[DS_LANG_KEY] ?: LangPrefs.KEY_SYSTEM
        if (dsLang != LangPrefs.KEY_SYSTEM) saveLangSync(context, dsLang)
    }

    suspend fun saveNavOrder(context: Context, order: List<String>) {
        context.dataStore.edit { it[NAV_ORDER_KEY] = order.joinToString(",") }
    }

    suspend fun loadNavOrder(context: Context): List<String> {
        val prefs = context.dataStore.data.first()
        val raw = prefs[NAV_ORDER_KEY] ?: DEFAULT_NAV_ORDER
        return raw.split(",").filter { it in listOf("todo", "note", "work") }
    }

    suspend fun setConsentAgreed(context: Context, agreed: Boolean) {
        context.dataStore.edit { it[CONSENT_KEY] = if (agreed) "agreed" else "" }
    }

    suspend fun hasConsent(context: Context): Boolean {
        return context.dataStore.data.first()[CONSENT_KEY] == "agreed"
    }

    suspend fun setAnalyticsOptedOut(context: Context, off: Boolean) {
        context.dataStore.edit { it[ANALYTICS_KEY] = if (off) "off" else "on" }
    }

    suspend fun analyticsOptedOut(context: Context): Boolean {
        return context.dataStore.data.first()[ANALYTICS_KEY] == "off"
    }

    suspend fun analyticsDid(context: Context): String {
        val prefs = context.dataStore.data.first()
        return prefs[DID_KEY] ?: run {
            val id = "d-" + UUID.randomUUID().toString()
            context.dataStore.edit { it[DID_KEY] = id }
            id
        }
    }

    suspend fun markInstalled(context: Context) {
        context.dataStore.edit { it[INSTALLED_KEY] = "1" }
    }

    suspend fun isInstalled(context: Context): Boolean {
        return context.dataStore.data.first()[INSTALLED_KEY] == "1"
    }
}
