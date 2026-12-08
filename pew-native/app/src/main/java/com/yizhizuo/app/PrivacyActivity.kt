package com.yizhizuo.app

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class PrivacyActivity : BaseActivity() {

    private lateinit var radioOn: ImageView
    private lateinit var radioOff: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacy)

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener { finish() }

        findViewById<LinearLayout>(R.id.privacy_policy_row)?.setOnClickListener {
            startActivity(android.content.Intent(this, PolicyActivity::class.java))
        }

        radioOn = findViewById(R.id.radio_on)
        radioOff = findViewById(R.id.radio_off)

        findViewById<LinearLayout>(R.id.opt_on).setOnClickListener { select(on = true) }
        findViewById<LinearLayout>(R.id.opt_off).setOnClickListener { select(on = false) }

        refresh()
    }

    private fun refresh() {
        lifecycleScope.launch {
            val on = !PrefsStore.analyticsOptedOut(this@PrivacyActivity)
            radioOn.background = getDrawable(if (on) R.drawable.radio_on else R.drawable.radio_off)
            radioOff.background = getDrawable(if (!on) R.drawable.radio_on else R.drawable.radio_off)
        }
    }

    private fun select(on: Boolean) {
        lifecycleScope.launch {
            PrefsStore.setAnalyticsOptedOut(this@PrivacyActivity, !on)
            Toast.makeText(
                this@PrivacyActivity,
                if (on) R.string.analytics_toast_on else R.string.analytics_toast_off,
                Toast.LENGTH_SHORT
            ).show()
            refresh()
        }
    }
}
