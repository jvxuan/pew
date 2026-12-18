package com.yizhizuo.app

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    private val onClick: (ItemEntity) -> Unit,
    private val onToggleDone: (ItemEntity, Boolean) -> Unit,
    private val onMove: (String, Int) -> Unit,
    private val onEnterCategory: (String) -> Unit
) : RecyclerView.Adapter<ItemAdapter.VH>() {

    private val items = mutableListOf<ItemEntity>()
    private var overview = false
    private var sortMode = false
    private var counts: Map<String, Int> = emptyMap()

    fun submit(list: List<ItemEntity>, overview: Boolean, sortMode: Boolean, counts: Map<String, Int> = emptyMap()) {
        items.clear()
        items.addAll(list)
        this.overview = overview
        this.sortMode = sortMode
        this.counts = counts
        notifyDataSetChanged()
    }

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val index: TextView = view.findViewById(R.id.item_index)
        val title: TextView = view.findViewById(R.id.item_title)
        val body: TextView = view.findViewById(R.id.item_body)
        val category: TextView = view.findViewById(R.id.item_category)
        val catCount: TextView = view.findViewById(R.id.item_cat_count)
        val catArrow: ImageView = view.findViewById(R.id.item_cat_arrow)
        val catBadge: View = view.findViewById(R.id.cat_badge)
        val catHeader: View = view.findViewById(R.id.cat_header)
        val check: ImageView = view.findViewById(R.id.chk_done)
        val checkZone: View = view.findViewById(R.id.check_zone)
        val textZone: View = view.findViewById(R.id.item_text_zone)
        val moveCtrl: View = view.findViewById(R.id.move_ctrl)
        val moveUp: ImageButton = view.findViewById(R.id.move_up)
        val moveDown: ImageButton = view.findViewById(R.id.move_down)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_row, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val ctx = holder.itemView.context
        val locked = sortMode && (item.pinned || item.done)

        holder.index.text = (position + 1).toString()
        holder.index.visibility = if (overview || item.done) View.GONE else View.VISIBLE
        val zoneLp = holder.textZone.layoutParams as ViewGroup.MarginLayoutParams
        zoneLp.marginStart = if (overview) 0 else (10 * ctx.resources.displayMetrics.density).toInt()

        // 总览隐藏勾选；排序态下可排序条目隐藏勾选，锁定条目保留。
        val showCheck = when {
            overview -> false
            sortMode -> locked
            else -> true
        }
        holder.check.visibility = if (showCheck) View.VISIBLE else View.GONE
        holder.check.background = ctx.getDrawable(if (item.done) R.drawable.chk_on else R.drawable.chk_off)

        val titleText = item.title.ifBlank { item.body }
        holder.title.text = titleText.ifBlank { ctx.getString(R.string.card_untitled) }
        holder.body.text = item.body
        holder.body.visibility = if (item.done || item.body.isBlank()) View.GONE else View.VISIBLE
        holder.category.text = CatLabels.label(ctx, item.category)
        val showCat = overview
        holder.catHeader.visibility = if (showCat) View.VISIBLE else View.GONE
        holder.catBadge.visibility = if (showCat) View.VISIBLE else View.GONE
        holder.category.visibility = if (showCat) View.VISIBLE else View.GONE
        holder.catCount.visibility = if (showCat) View.VISIBLE else View.GONE
        holder.catArrow.visibility = if (showCat) View.VISIBLE else View.GONE
        if (showCat) {
            holder.catCount.text = (counts[item.category] ?: 0).toString()
            holder.catArrow.setImageResource(R.drawable.ic_arrow_down)
            holder.catArrow.rotation = -90f
            holder.catArrow.imageTintList = android.content.res.ColorStateList.valueOf(
                ContextCompat.getColor(ctx, R.color.faint)
            )
            holder.category.setTextColor(
                ContextCompat.getColor(ctx, if (overview) R.color.brand else R.color.faint)
            )
            holder.catHeader.setOnClickListener(null)
            holder.catArrow.setOnClickListener(null)
        } else {
            holder.catHeader.setOnClickListener(null)
            holder.catArrow.setOnClickListener(null)
        }

        when {
            item.done -> {
                holder.title.paintFlags = holder.title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                holder.title.setTextColor(ContextCompat.getColor(ctx, R.color.muted))
            }
            else -> {
                holder.title.paintFlags = holder.title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                holder.title.setTextColor(ContextCompat.getColor(ctx, R.color.text))
            }
        }

        // 排序态：仅可排序条目显示上下箭头与黄边框；首要/已勾选锁定行保持原背景与尺寸。
        if (sortMode && !overview) {
            holder.moveCtrl.visibility = if (locked) View.GONE else View.VISIBLE
        } else {
            holder.moveCtrl.visibility = View.GONE
        }
        val bgRes = when {
            overview -> R.drawable.card_bg_overview
            sortMode && !locked -> R.drawable.card_bg_sort
            item.done -> R.drawable.card_bg_done
            position == 0 -> R.drawable.card_bg_first
            else -> R.drawable.card_bg
        }
        holder.itemView.background = ctx.getDrawable(bgRes)

        if (sortMode && !locked) {
            val prev = items.getOrNull(position - 1)
            val next = items.getOrNull(position + 1)
            val upBlocked = prev == null || prev.pinned || prev.done
            val downBlocked = next == null || next.pinned || next.done
            holder.moveUp.isEnabled = !upBlocked
            holder.moveDown.isEnabled = !downBlocked
            holder.moveUp.alpha = if (upBlocked) 0.35f else 1f
            holder.moveDown.alpha = if (downBlocked) 0.35f else 1f
            holder.moveUp.setOnClickListener { onMove(item.id, -1) }
            holder.moveDown.setOnClickListener { onMove(item.id, 1) }
        }

        // 总览：整行容器（含文字、分类名、计数、箭头、右侧槽位）任意位置点击即进入分类；
        // 具体分类列表：文本区进编辑，勾选区切完成。
        holder.checkZone.visibility = if (overview) View.VISIBLE else holder.check.visibility
        val enter = View.OnClickListener { onEnterCategory(item.category) }
        if (overview) {
            holder.itemView.setOnClickListener(enter)
            holder.textZone.setOnClickListener(enter)
            holder.catHeader.setOnClickListener(enter)
            holder.category.setOnClickListener(enter)
            holder.title.setOnClickListener(enter)
            holder.body.setOnClickListener(enter)
            holder.catCount.setOnClickListener(enter)
            holder.catBadge.setOnClickListener(enter)
            holder.catArrow.setOnClickListener(enter)
            holder.checkZone.setOnClickListener(enter)
        } else {
            val edit = View.OnClickListener { onClick(item) }
            holder.itemView.setOnClickListener(edit)
            holder.textZone.setOnClickListener(edit)
            holder.title.setOnClickListener(edit)
            holder.body.setOnClickListener(edit)
            holder.checkZone.setOnClickListener { onToggleDone(item, !item.done) }
            holder.catHeader.setOnClickListener(null)
            holder.category.setOnClickListener(null)
            holder.catCount.setOnClickListener(null)
            holder.catBadge.setOnClickListener(null)
            holder.catArrow.setOnClickListener(null)
            // 回收复用：清掉总览态残留的 clickable 标记，避免空监听吞掉正文点击。
            listOf(holder.catHeader, holder.category, holder.catCount, holder.catBadge, holder.catArrow)
                .forEach { it.isClickable = false }
        }
    }

    override fun getItemCount(): Int = items.size
}
