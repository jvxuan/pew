package com.yizhizuo.app

import android.content.Context
import android.os.Build
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import java.util.UUID

/** 匿名统计：仅上报匿名设备与版本信息（did/event/os/os_version/lang/app_version），不含条目文字、页面访问或条目数量。 */
object Analytics {

    private const val STATS_URL = "https://shldimmblqotgiluyhex.supabase.co"
    private const val STATS_KEY = "sb_publishable__QN_48AMvnZsUk8DJZ9U6A_mtl9pUgB"

    fun track(context: Context, event: String) {
        CoroutineScope(Dispatchers.IO).launch {
            runCatching {
                if (PrefsStore.analyticsOptedOut(context)) return@runCatching
                val did = PrefsStore.analyticsDid(context)
                val env = JSONObject().apply {
                    put("os", "Android")
                    put("os_version", Build.VERSION.RELEASE ?: "")
                    put("lang", Locale.getDefault().language)
                }
                val row = JSONObject().apply {
                    put("did", did)
                    put("event", event)
                    put("app_version", App.versionName(context))
                    put("os", env.getString("os"))
                    put("os_version", env.getString("os_version"))
                    put("lang", env.getString("lang"))
                }
                post(row)
            }
        }
    }

    private suspend fun post(row: JSONObject) = withContext(Dispatchers.IO) {
        val conn = (URL("$STATS_URL/rest/v1/pew_events").openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            setRequestProperty("apikey", STATS_KEY)
            setRequestProperty("Authorization", "Bearer $STATS_KEY")
            setRequestProperty("Content-Type", "application/json")
            setRequestProperty("Prefer", "return=minimal")
            doOutput = true
            connectTimeout = 8000
            readTimeout = 8000
        }
        conn.outputStream.use { it.write(row.toString().toByteArray()) }
        conn.responseCode
        conn.disconnect()
    }
}
