package com.yizhizuo.app

import android.app.Application
import android.content.Context
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        installCrashHandler()
        // 必须在任何 Activity attachBaseContext 之前同步读取已保存语言，
        // 否则冷启动时上下文先按系统语言包装，胶囊回显与界面语言会不一致。
        runBlocking {
            PrefsStore.migrateLangIfNeeded(this@App)
            LangPrefs.current = loadLangSync(this@App)
        }
        MainScope().launch {
            if (PrefsStore.hasConsent(this@App)) {
                val installed = PrefsStore.isInstalled(this@App)
                Analytics.track(this@App, if (installed) "launch" else "install")
                PrefsStore.markInstalled(this@App)
            }
        }
    }

    /** 未捕获异常落盘到 filesDir 与外部公共目录 crash.txt；随后转默认处理器。 */
    private fun installCrashHandler() {
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            runCatching {
                CrashReport.record(this@App, throwable)
            }
            previous?.uncaughtException(thread, throwable)
        }
    }

    companion object {
        fun versionName(context: Context): String = try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: ""
        } catch (_: Exception) {
            ""
        }
    }
}
