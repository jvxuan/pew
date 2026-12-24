package com.yizhizuo.app

import android.app.Activity
import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

/**
 * 语言选择底部抽屉：与分类选择、排序抽屉同一套样式（拉手 + 标题行 + 单选列表 + 底部取消）。
 * 选中后写偏好、关闭抽屉，再由 [onChange] 触发页面重建。
 */
object LangSheet {

    fun show(activity: Activity, onChange: () -> Unit) {
        LangPrefs.current = loadLangSync(activity)
        val keys = LangPrefs.PICKER_KEYS

        val dlg = Dialog(activity)
        dlg.setContentView(R.layout.lang_picker_dialog)
        dlg.setCanceledOnTouchOutside(true)
        dlg.window?.apply {
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val lp = attributes
            lp.width = android.view.WindowManager.LayoutParams.MATCH_PARENT
            lp.height = android.view.WindowManager.LayoutParams.WRAP_CONTENT
            lp.gravity = Gravity.BOTTOM
            attributes = lp
        }

        val list = dlg.findViewById<LinearLayout>(R.id.lang_list)
        SheetDrag.attach(
            dlg.findViewById(R.id.sheet_handle),
            dlg.findViewById(R.id.sheet_root)
        ) { dlg.dismiss() }

        keys.forEach { key ->
            val row = LayoutInflater.from(activity)
                .inflate(R.layout.lang_item, list, false)
            row.findViewById<TextView>(R.id.lang_name).text =
                activity.getString(LangPrefs.labelRes(key))
            val active = key == LangPrefs.current
            row.background = activity.getDrawable(
                if (active) R.drawable.cp_item_bg_active else R.drawable.cm_item_bg
            )
            row.findViewById<ImageView>(R.id.lang_check).visibility =
                if (active) View.VISIBLE else View.GONE
            row.setOnClickListener {
                saveLangSync(activity, key)
                LangPrefs.current = key
                dlg.dismiss()
                onChange()
            }
            list.addView(row)
        }

        dlg.findViewById<Button>(R.id.lang_close).setOnClickListener { dlg.dismiss() }
        dlg.findViewById<ImageButton>(R.id.lang_dismiss).setOnClickListener { dlg.dismiss() }
        dlg.show()
    }
}
