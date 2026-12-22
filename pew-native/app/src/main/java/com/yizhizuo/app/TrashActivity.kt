package com.yizhizuo.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TrashActivity : BaseActivity() {

    private lateinit var repository: ItemRepository
    private lateinit var adapter: TrashAdapter
    private lateinit var emptyView: View
    private var currentKind: String = MainActivity.KIND_TODO
    private var collectJob: Job? = null

    private val kinds = listOf(
        MainActivity.KIND_TODO to R.string.nav_todo,
        MainActivity.KIND_NOTE to R.string.nav_note,
        MainActivity.KIND_WORK to R.string.nav_work
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trash)

        repository = ItemRepository(AppDb.get(this).itemDao(), AppDb.get(this).catMetaDao())

        val list = findViewById<RecyclerView>(R.id.trash_list)
        list.layoutManager = LinearLayoutManager(this)
        adapter = TrashAdapter(
            onRestore = { item ->
                lifecycleScope.launch {
                    repository.restore(item)
                    Toast.makeText(this@TrashActivity, R.string.toast_restored, Toast.LENGTH_SHORT).show()
                }
            },
            onForever = { item -> confirmForever(item) }
        )
        list.adapter = adapter
        emptyView = findViewById(R.id.empty_container)

        findViewById<android.widget.ImageButton>(R.id.btn_back).setOnClickListener { finish() }

        renderChips()
        refresh()
    }

    private fun renderChips() {
        val bar = findViewById<LinearLayout>(R.id.chip_bar)
        bar.removeAllViews()
        kinds.forEach { (kind, labelRes) ->
            val tv = TextView(this).apply {
                setText(labelRes)
                textSize = 14f
                gravity = android.view.Gravity.CENTER
                val padH = (14 * resources.displayMetrics.density).toInt()
                val padV = (8 * resources.displayMetrics.density).toInt()
                setPadding(padH, padV, padH, padV)
                setOnClickListener {
                    currentKind = kind
                    renderChips(); refresh()
                }
                if (kind == currentKind) {
                    setBackgroundResource(R.drawable.btn_primary)
                    setTextColor(getColor(R.color.panel))
                    setTypeface(android.graphics.Typeface.DEFAULT_BOLD)
                } else {
                    setBackgroundResource(R.drawable.chip_normal_white)
                    setTextColor(getColor(R.color.muted))
                    setTypeface(android.graphics.Typeface.DEFAULT)
                }
            }
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.marginEnd = 24
            bar.addView(tv, lp)
        }
    }

    private fun refresh() {
        collectJob?.cancel()
        collectJob = lifecycleScope.launch {
            repository.observeTrash(currentKind).collectLatest { rows ->
                adapter.submit(rows)
                emptyView.visibility = if (rows.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    private fun confirmForever(item: ItemEntity) {
        showConfirm(R.string.trash_forever, R.string.trash_forever_msg, R.string.trash_forever) {
            lifecycleScope.launch {
                repository.hardDelete(item)
                Toast.makeText(this@TrashActivity, R.string.toast_deleted, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun confirmEmptyTrash() {
        showConfirm(R.string.trash_empty_bin, R.string.trash_empty_msg, R.string.trash_empty_bin) {
            lifecycleScope.launch {
                repository.emptyTrash(currentKind)
            }
        }
    }

    /** 与编辑器删除弹窗同一套 dialog_modal 样式：顶部居中拉手 + 标题/说明 + 右侧主按钮。 */
    private fun showConfirm(titleRes: Int, msgRes: Int, okRes: Int, onOk: () -> Unit) {
        val dlg = android.app.Dialog(this)
        dlg.setContentView(R.layout.dialog_modal)
        dlg.window?.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(0x00000000))
        dlg.window?.setLayout(
            android.view.WindowManager.LayoutParams.MATCH_PARENT,
            android.view.WindowManager.LayoutParams.WRAP_CONTENT
        )
        dlg.window?.attributes?.horizontalMargin = 0.10f
        val title = dlg.findViewById<TextView>(R.id.modal_title)
        val msg = dlg.findViewById<TextView>(R.id.modal_msg)
        val cancel = dlg.findViewById<Button>(R.id.modal_cancel)
        val ok = dlg.findViewById<Button>(R.id.modal_ok)
        val close = dlg.findViewById<ImageButton>(R.id.modal_close)
        val handle = dlg.findViewById<View>(R.id.modal_handle)
        handle.visibility = View.VISIBLE
        title.setText(titleRes)
        msg.visibility = View.VISIBLE
        msg.setText(msgRes)
        ok.setText(okRes)
        ok.background = getDrawable(R.drawable.btn_danger)
        ok.setTextColor(getColor(R.color.panel))
        close.visibility = View.VISIBLE
        close.setOnClickListener { dlg.dismiss() }
        cancel.visibility = View.GONE
        ok.setOnClickListener {
            onOk()
            dlg.dismiss()
        }
        dlg.show()
    }

    class TrashAdapter(
        private val onRestore: (ItemEntity) -> Unit,
        private val onForever: (ItemEntity) -> Unit
    ) : RecyclerView.Adapter<TrashAdapter.VH>() {

        private val items = mutableListOf<ItemEntity>()

        fun submit(list: List<ItemEntity>) {
            items.clear()
            items.addAll(list)
            notifyDataSetChanged()
        }

        inner class VH(view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = view.findViewById(R.id.trash_title)
            val body: TextView = view.findViewById(R.id.trash_body)
            val restore: Button = view.findViewById(R.id.btn_restore)
            val forever: Button = view.findViewById(R.id.btn_forever)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
            val v = LayoutInflater.from(parent.context).inflate(R.layout.trash_row, parent, false)
            return VH(v)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            val item = items[position]
            holder.title.text = item.title.ifBlank { item.body }.ifBlank {
                holder.itemView.context.getString(R.string.card_untitled)
            }
            holder.body.text = item.body
            holder.body.visibility = if (item.body.isBlank()) View.GONE else View.VISIBLE
            holder.restore.setOnClickListener { onRestore(item) }
            holder.forever.setOnClickListener { onForever(item) }
        }

        override fun getItemCount(): Int = items.size
    }
}
