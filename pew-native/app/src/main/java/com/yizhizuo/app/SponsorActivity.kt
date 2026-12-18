package com.yizhizuo.app

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class SponsorActivity : BaseActivity() {

    private companion object {
        const val CH_WECHAT = "wechat"
        const val CH_ALIPAY = "alipay"
        const val CH_INTL = "international"
        const val PAYPAL_URL = "https://paypal.me/jvxuan"
        const val KOFI_URL = "https://ko-fi.com/jvxuan"
    }

    private lateinit var body: LinearLayout
    private lateinit var contentCard: View
    private lateinit var tabWechat: Button
    private lateinit var tabAlipay: Button
    private lateinit var tabIntl: Button
    private var channel = CH_WECHAT

    private fun hasIntl() = PAYPAL_URL.isNotEmpty() || KOFI_URL.isNotEmpty()

    override fun dispatchTouchEvent(ev: android.view.MotionEvent): Boolean {
        if (ev.action == android.view.MotionEvent.ACTION_DOWN && ::contentCard.isInitialized) {
            val loc = IntArray(2)
            contentCard.getLocationOnScreen(loc)
            val rect = android.graphics.Rect(
                loc[0], loc[1], loc[0] + contentCard.width, loc[1] + contentCard.height
            )
            // 按下点落在底部内容卡之外（遮罩区域）才关闭；卡片内的按钮点击正常透传
            if (!rect.contains(ev.rawX.toInt(), ev.rawY.toInt())) {
                finish()
                return true
            }
        }
        return super.dispatchTouchEvent(ev)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sponsor)

        window?.apply {
            setBackgroundDrawable(android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT))
            addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)
            setDimAmount(0.45f)
            val lp = attributes
            lp.width = android.view.WindowManager.LayoutParams.MATCH_PARENT
            lp.height = android.view.WindowManager.LayoutParams.MATCH_PARENT
            attributes = lp
        }

        contentCard = findViewById(R.id.sp_content)
        // 固定为贴合二维码布局的高度（约 430dp）：切换收款方式时不再伸缩，也不留大片空白
        contentCard.layoutParams = contentCard.layoutParams.apply {
            height = dp(430)
        }
        SheetDrag.attach(findViewById(R.id.sheet_handle), contentCard) { finish() }
        findViewById<android.widget.ImageButton>(R.id.btn_back).setOnClickListener { finish() }

        body = findViewById(R.id.sp_body)
        tabWechat = findViewById(R.id.sp_tab_wechat)
        tabAlipay = findViewById(R.id.sp_tab_alipay)
        tabIntl = findViewById(R.id.sp_tab_intl)

        findViewById<TextView>(R.id.sp_thanks_main).text = getString(R.string.sponsor_thanks_main)
        findViewById<TextView>(R.id.sp_thanks_cta).text = getString(R.string.sponsor_thanks_cta)

        tabWechat.isAllCaps = false
        tabAlipay.isAllCaps = false
        tabIntl.isAllCaps = false

        tabWechat.setOnClickListener { channel = CH_WECHAT; render() }
        tabAlipay.setOnClickListener { channel = CH_ALIPAY; render() }
        tabIntl.setOnClickListener { channel = CH_INTL; render() }

        render()
    }

    private fun render() {
        if (channel == CH_INTL && !hasIntl()) channel = CH_WECHAT

        tabWechat.text = getString(R.string.sponsor_wechat)
        tabAlipay.text = getString(R.string.sponsor_alipay)
        tabIntl.text = getString(R.string.sponsor_international)
        tabIntl.visibility = if (hasIntl()) android.view.View.VISIBLE else android.view.View.GONE

        setTab(tabWechat, channel == CH_WECHAT)
        setTab(tabAlipay, channel == CH_ALIPAY)
        setTab(tabIntl, channel == CH_INTL)

        body.removeAllViews()
        when (channel) {
            CH_WECHAT -> addQr(R.drawable.sponsor_wechat)
            CH_ALIPAY -> addQr(R.drawable.sponsor_alipay)
            else -> renderIntl()
        }
    }

    private fun setTab(btn: Button, active: Boolean) {
        btn.background = getDrawable(if (active) R.drawable.btn_primary else R.drawable.sp_tab_normal)
        btn.setTextColor(getColor(if (active) R.color.panel else R.color.muted))
        btn.setTypeface(
            if (active) android.graphics.Typeface.DEFAULT_BOLD else android.graphics.Typeface.DEFAULT
        )
    }

    private fun addQr(res: Int) {
        val iv = ImageView(this).apply {
            setImageResource(res)
            scaleType = ImageView.ScaleType.CENTER_INSIDE
            background = getDrawable(R.drawable.input_box)
            val pad = dp(12)
            setPadding(pad, pad, pad, pad)
            val lp = LinearLayout.LayoutParams(dp(180), dp(180))
            lp.gravity = Gravity.CENTER
            layoutParams = lp
        }
        body.addView(iv)
    }

    private fun renderIntl() {
        val rows = listOf(
            getString(R.string.sponsor_paypal) to PAYPAL_URL,
            getString(R.string.sponsor_kofi) to KOFI_URL
        ).filter { it.second.isNotEmpty() }
        if (rows.isEmpty()) {
            addEmpty()
            return
        }
        rows.forEach { (label, value) -> addAddrRow(label, value) }
    }

    private fun addAddrRow(label: String, value: String) {
        val row = LayoutInflater.from(this).inflate(R.layout.sp_addr_row, body, false)
        val text = row.findViewById<TextView>(R.id.addr_text)
        text.text = "$label：$value"
        text.setOnClickListener { openUrl(value) }
        val copyBtn = row.findViewById<Button>(R.id.addr_copy)
        copyBtn.isAllCaps = false
        copyBtn.setOnClickListener { copyValue(value) }
        body.addView(row)
    }

    private fun openUrl(url: String) {
        runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    private fun copyValue(value: String) {
        val cm = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("sponsor", value))
        Toast.makeText(this, R.string.sponsor_copied, Toast.LENGTH_SHORT).show()
    }

    private fun addEmpty() {
        val t = TextView(this).apply {
            text = getString(R.string.sponsor_empty)
            textSize = 13f
            setTextColor(getColor(R.color.muted))
            gravity = Gravity.CENTER
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.topMargin = dp(40)
            lp.bottomMargin = dp(40)
            layoutParams = lp
        }
        body.addView(t)
    }

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()
}
