package com.yizhizuo.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.ImageButton
import android.widget.TextView

class AboutActivity : BaseActivity() {

    private companion object {
        const val RELEASES_URL = "https://github.com/jvxuan/pew/releases"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener { finish() }

        val descTv = findViewById<TextView>(R.id.about_desc)
        val desc = getString(R.string.about_desc)
        val descSp = SpannableString(desc)
        val lastBreak = desc.lastIndexOf('\n')
        if (lastBreak >= 0) {
            descSp.setSpan(
                ForegroundColorSpan(getColor(R.color.brand)),
                lastBreak + 1, desc.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        descTv.text = descSp
        findViewById<TextView>(R.id.about_note).text = getString(R.string.about_note)
        findViewById<TextView>(R.id.about_meta).text = getString(R.string.about_meta)
        findViewById<TextView>(R.id.about_author).text = getString(R.string.about_author)
        findViewById<TextView>(R.id.about_author_bio).text = getString(R.string.about_author_bio)

        val version = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: ""
        } catch (_: Exception) { "" }
        findViewById<TextView>(R.id.about_version).text =
            "${getString(R.string.about_version)}: $version"

        findViewById<android.view.View>(R.id.about_update).setOnClickListener {
            runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(RELEASES_URL))) }
        }
    }
}
