package com.yizhizuo.app

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import android.graphics.drawable.TransitionDrawable
import kotlinx.coroutines.launch

class SettingsActivity : BaseActivity() {

    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        list = findViewById(R.id.settings_list)
        findViewById<android.widget.ImageButton>(R.id.btn_back).setOnClickListener { finish() }

        addRow(R.drawable.ic_set_language, R.string.setting_language) { showLangPicker() }
        addRow(R.drawable.ic_set_navorder, R.string.setting_navOrder) { showNavOrderPicker() }
        addRow(R.drawable.ic_set_backup, R.string.setting_backup) {
            startActivity(Intent(this, BackupActivity::class.java))
        }
        addRow(R.drawable.ic_set_trash, R.string.setting_trash) {
            startActivity(Intent(this, TrashActivity::class.java))
        }
        addRow(R.drawable.ic_set_sponsor, R.string.setting_sponsor) {
            startActivity(Intent(this, SponsorActivity::class.java))
        }
        addRow(R.drawable.ic_set_privacy, R.string.setting_privacy) {
            startActivity(Intent(this, PrivacyActivity::class.java))
        }
        addRow(R.drawable.ic_set_about, R.string.setting_about) {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

    private fun showLangPicker() {
        LangPrefs.current = loadLangSync(this@SettingsActivity)
        val keys = listOf(
            LangPrefs.KEY_SYSTEM, LangPrefs.KEY_ZH, LangPrefs.KEY_ZH_TW, LangPrefs.KEY_EN,
            LangPrefs.KEY_JA, LangPrefs.KEY_KO, LangPrefs.KEY_ES, LangPrefs.KEY_FR, LangPrefs.KEY_DE
        )
        val labels = listOf(
            getString(R.string.lang_system), getString(R.string.lang_zh),
            getString(R.string.lang_zh_tw), getString(R.string.lang_en),
            getString(R.string.lang_ja), getString(R.string.lang_ko),
            getString(R.string.lang_es), getString(R.string.lang_fr), getString(R.string.lang_de)
        )
        val checked = keys.indexOf(LangPrefs.current).coerceAtLeast(0)
        AlertDialog.Builder(this@SettingsActivity)
            .setTitle(R.string.setting_language)
            .setSingleChoiceItems(labels.toTypedArray(), checked) { _, which ->
                val chosen = keys[which]
                saveLangSync(this@SettingsActivity, chosen)
                LangPrefs.current = chosen
                recreate()
            }
            .show()
    }

    private fun navLabel(key: String): String = when (key) {
        "note" -> getString(R.string.nav_note)
        "work" -> getString(R.string.nav_work)
        else -> getString(R.string.nav_todo)
    }

    private fun showNavOrderPicker() {
        lifecycleScope.launch {
            val keys = PrefsStore.loadNavOrder(this@SettingsActivity).toMutableList()
            val dialog = android.app.Dialog(this@SettingsActivity)
            dialog.setContentView(R.layout.nav_order_dialog)
            val list = dialog.findViewById<LinearLayout>(R.id.no_list)
            SheetDrag.attach(
                dialog.findViewById(R.id.sheet_handle),
                dialog.findViewById(R.id.sheet_root)
            ) { dialog.dismiss() }

            var highlightKey: String? = null
            var highlightRow: View? = null
            var redraw: () -> Unit = {}

            fun moveNavItem(idx: Int, dir: Int) {
                val j = idx + dir
                if (j < 0 || j >= keys.size) return
                val moved = keys[idx]
                val t = keys[idx]; keys[idx] = keys[j]; keys[j] = t
                highlightKey = moved
                redraw()
                val row = highlightRow
                highlightKey = null
                highlightRow = null
                if (row != null) {
                    val hl = ContextCompat.getDrawable(this@SettingsActivity, R.drawable.cm_item_highlight)
                        ?.constantState?.newDrawable()
                    val bg = ContextCompat.getDrawable(this@SettingsActivity, R.drawable.cm_item_bg)
                        ?.constantState?.newDrawable()
                    if (hl != null && bg != null) {
                        val td = TransitionDrawable(arrayOf(hl, bg))
                        row.background = td
                        td.startTransition(1000)
                        row.postDelayed({ row.setBackgroundResource(R.drawable.cm_item_bg) }, 1000)
                    } else {
                        row.setBackgroundResource(R.drawable.cm_item_bg)
                    }
                }
            }

            fun renderRows() {
                list.removeAllViews()
                highlightRow = null
                keys.forEachIndexed { idx, key ->
                    val row = LayoutInflater.from(this@SettingsActivity)
                        .inflate(R.layout.nav_order_item, list, false)
                    if (key == highlightKey) {
                        row.setBackgroundResource(R.drawable.cm_item_highlight)
                        highlightRow = row
                    } else {
                        row.setBackgroundResource(R.drawable.cm_item_bg)
                    }
                    row.findViewById<TextView>(R.id.no_name).text = navLabel(key)
                    val up = row.findViewById<ImageButton>(R.id.no_up)
                    val down = row.findViewById<ImageButton>(R.id.no_down)
                    up.isEnabled = idx > 0
                    down.isEnabled = idx < keys.size - 1
                    up.alpha = if (idx > 0) 1f else 0.35f
                    down.alpha = if (idx < keys.size - 1) 1f else 0.35f
                    up.setOnClickListener { moveNavItem(idx, -1) }
                    down.setOnClickListener { moveNavItem(idx, 1) }
                    list.addView(row)
                }
            }
            redraw = { renderRows() }

            redraw()

            dialog.findViewById<Button>(R.id.no_done).setOnClickListener {
                lifecycleScope.launch {
                    PrefsStore.saveNavOrder(this@SettingsActivity, keys)
                }
                dialog.dismiss()
            }
            dialog.show()
        }
    }

    private fun addRow(iconRes: Int, labelRes: Int, action: () -> Unit) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER_VERTICAL
            background = getDrawable(R.drawable.input_box)
            val hPad = dp(16)
            setPadding(hPad, dp(14), hPad, dp(14))
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.bottomMargin = dp(10)
            layoutParams = lp
            setOnClickListener { action() }
        }
        val icon = ImageView(this).apply {
            setImageResource(iconRes)
            layoutParams = LinearLayout.LayoutParams(dp(20), dp(20)).apply {
                marginEnd = dp(8)
            }
        }
        val label = TextView(this).apply {
            text = getString(labelRes)
            textSize = 14f
            setTextColor(getColor(R.color.text))
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        val arrow = ImageView(this).apply {
            setImageResource(R.drawable.ic_arrow_down)
            rotation = -90f
            imageTintList = android.content.res.ColorStateList.valueOf(0xffb8b8b8.toInt())
            layoutParams = LinearLayout.LayoutParams(dp(18), dp(18))
        }
        row.addView(icon)
        row.addView(label)
        row.addView(arrow)
        list.addView(row)
    }

    private fun comingSoon() =
        Toast.makeText(this, R.string.common_coming_soon, Toast.LENGTH_SHORT).show()

    private fun dp(v: Int): Int =
        (v * resources.displayMetrics.density).toInt()
}
