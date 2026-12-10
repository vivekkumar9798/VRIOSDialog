package io.github.vivekkumar9798.vriosdialog.home

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.isVisible
import io.github.vivekkumar9798.vriosdialog.R
import io.github.vivekkumar9798.vriosdialog.databinding.ViewHomeRowBinding
import io.github.vivekkumar9798.vriosdialog.databinding.ViewHomeSectionBinding

class HomeRenderer(private val container: LinearLayout) {
    private val context = container.context
    private val inflater = LayoutInflater.from(context)

    fun render(sections: List<HomeSection>) {
        container.removeAllViews()
        sections.forEach { section ->
            val sectionBinding = ViewHomeSectionBinding.inflate(inflater, container, false)
            sectionBinding.sectionTitle.text = section.title
            section.rows.forEachIndexed { index, row ->
                if (index > 0) sectionBinding.sectionCard.addView(separator())
                sectionBinding.sectionCard.addView(rowView(row, sectionBinding.sectionCard))
            }
            sectionBinding.sectionCard.clipToOutline = true
            container.addView(sectionBinding.root)
        }
    }

    private fun rowView(row: HomeRow, parent: ViewGroup): View {
        val binding = ViewHomeRowBinding.inflate(inflater, parent, false)
        binding.rowTitle.text = row.title
        binding.rowSubtitle.text = row.subtitle
        binding.rowIcon.setImageResource(row.icon)
        ViewCompat.setBackgroundTintList(
            binding.rowIcon,
            ColorStateList.valueOf(ContextCompat.getColor(context, row.tileColor)),
        )
        when (row) {
            is HomeRow.Action -> {
                binding.rowChevron.isVisible = true
                binding.rowSwitch.isVisible = false
                binding.root.setOnClickListener { row.onClick() }
            }
            is HomeRow.Toggle -> {
                binding.rowChevron.isVisible = false
                binding.rowSwitch.isVisible = true
                binding.rowSwitch.isChecked = row.checked
                binding.rowSwitch.setOnCheckedChangeListener { _, checked -> row.onToggle(checked) }
                binding.root.setOnClickListener { binding.rowSwitch.toggle() }
            }
        }
        return binding.root
    }

    private fun separator(): View = View(context).apply {
        val inset = context.resources.getDimensionPixelSize(R.dimen.home_separator_inset)
        layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            context.resources.getDimensionPixelSize(R.dimen.home_separator_height),
        ).apply { marginStart = inset }
        setBackgroundColor(ContextCompat.getColor(context, R.color.home_separator))
    }
}
