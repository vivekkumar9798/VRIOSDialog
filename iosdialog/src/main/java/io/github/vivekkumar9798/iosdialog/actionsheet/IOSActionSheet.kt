package io.github.vivekkumar9798.iosdialog.actionsheet

import android.content.Context
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatDialog
import androidx.annotation.ColorInt
import androidx.annotation.StyleRes
import androidx.lifecycle.LifecycleOwner
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import io.github.vivekkumar9798.iosdialog.R
import io.github.vivekkumar9798.iosdialog.databinding.IosdialogActionSheetBinding
import io.github.vivekkumar9798.iosdialog.effects.DialogAnimation
import io.github.vivekkumar9798.iosdialog.effects.applyBackdrop
import io.github.vivekkumar9798.iosdialog.effects.copy
import io.github.vivekkumar9798.iosdialog.lifecycle.DialogLifecycleGuard
import io.github.vivekkumar9798.iosdialog.style.IOSDialogStyle
import io.github.vivekkumar9798.iosdialog.style.ResolvedStyle
import io.github.vivekkumar9798.iosdialog.theme.withIOSDialogTheme

class IOSActionSheet private constructor(context: Context, private val builder: Builder) :
    AppCompatDialog(context.withIOSDialogTheme(builder.themeResId), R.style.IOSActionSheetTheme) {
    private val binding = IosdialogActionSheetBinding.inflate(LayoutInflater.from(getContext()))
    private val lifecycleGuard = DialogLifecycleGuard(context, builder.lifecycleOwner) { dismiss() }
    private val resolved = ResolvedStyle(getContext(), builder.style)

    init {
        setContentView(binding.root)
        setCancelable(builder.cancelable)
        setCanceledOnTouchOutside(builder.cancelable)
        builder.onDismiss?.let { listener -> setOnDismissListener { listener() } }
        builder.animationStyle?.let { window?.setWindowAnimations(it) }
        val drawable = builder.backgroundDrawable
        binding.group.background = drawable ?: resolved.cardBackground()
        binding.cancel.background = drawable?.copy() ?: resolved.cardBackground()
        applyBackdrop(resolved, builder.backgroundBlur)

        val margin = resolved.sheetMarginPx
        binding.root.setPadding(margin, margin, margin, margin)
        (binding.cancel.layoutParams as ViewGroup.MarginLayoutParams).topMargin = resolved.sheetCancelSpacingPx
        binding.header.updatePadding(
            left = resolved.contentPaddingPx,
            top = resolved.sheetHeaderVerticalPaddingPx,
            right = resolved.contentPaddingPx,
            bottom = resolved.sheetHeaderVerticalPaddingPx,
        )
        (binding.subtitle.layoutParams as ViewGroup.MarginLayoutParams).topMargin =
            resolved.sheetTitleSubtitleSpacingPx
        resolved.styleTitle(binding.title)
        resolved.styleSubtitle(binding.subtitle)
        resolved.styleButton(binding.cancel, destructive = false, bold = true)

        val group = binding.group
        val cancel = binding.cancel
        group.clipToOutline = true
        cancel.clipToOutline = true

        binding.title.bindText(builder.title)
        binding.subtitle.bindText(builder.subtitle)
        val hasHeader = !builder.title.isNullOrEmpty() || !builder.subtitle.isNullOrEmpty()
        binding.header.visibility =
            if (hasHeader) View.VISIBLE else View.GONE

        builder.actions.forEachIndexed { index, action ->
            if (hasHeader || index > 0) group.addView(divider())
            group.addView(actionRow(action))
        }
        group.visibility =
            if (hasHeader || builder.actions.isNotEmpty()) View.VISIBLE else View.GONE

        val cancelText = builder.cancelText
        if (cancelText == null) {
            cancel.visibility = View.GONE
        } else {
            cancel.text = cancelText
            cancel.setOnClickListener {
                builder.onCancelClick?.invoke(this)
                dismiss()
            }
        }

        val basePadding = binding.root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bottom = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
            v.updatePadding(bottom = basePadding + bottom)
            insets
        }
    }

    override fun show() {
        if (isShowing) return
        if (!lifecycleGuard.canShow()) {
            Log.w(TAG, "Not showing: the screen is finishing or destroyed")
            return
        }
        lifecycleGuard.attach()
        try {
            super.show()
        } catch (e: Exception) {
            lifecycleGuard.detach()
            Log.w(TAG, "Could not show action sheet", e)
        }
    }

    override fun dismiss() {
        lifecycleGuard.detach()
        if (!isShowing) return
        try {
            super.dismiss()
        } catch (e: Exception) {
            Log.w(TAG, "Could not dismiss action sheet", e)
        }
    }

    override fun onStart() {
        super.onStart()
        val res = context.resources
        val width = minOf(res.displayMetrics.widthPixels, resolved.sheetMaxWidthPx)
        window?.apply {
            setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT)
            setGravity(Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL)
        }
    }

    private fun TextView.bindText(value: CharSequence?) {
        text = value
        visibility = if (value.isNullOrEmpty()) View.GONE else View.VISIBLE
    }

    private fun divider() = View(context).apply {
        layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            resolved.dividerThickness(),
        )
        resolved.styleDivider(this)
    }

    private fun actionRow(action: Action): TextView =
        TextView(context, null, 0, R.style.IOSDialogButton).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
            )
            text = action.text
            resolved.styleButton(this, action.destructive, bold = false)
            setOnClickListener {
                action.onClick?.invoke(this@IOSActionSheet)
                dismiss()
            }
        }

    internal class Action(
        val text: CharSequence,
        val destructive: Boolean,
        val onClick: ((IOSActionSheet) -> Unit)?,
    )

    class Builder(private val context: Context) {
        internal var title: CharSequence? = null
        internal var subtitle: CharSequence? = null
        internal val actions = mutableListOf<Action>()
        internal var cancelText: CharSequence? = null
        internal var onCancelClick: ((IOSActionSheet) -> Unit)? = null
        internal var cancelable: Boolean = true
        internal var onDismiss: (() -> Unit)? = null
        @StyleRes internal var themeResId: Int = 0
        internal var lifecycleOwner: LifecycleOwner? = null
        internal var backgroundBlur: Boolean = true
        @StyleRes internal var animationStyle: Int? = null
        internal var backgroundDrawable: Drawable? = null
        internal var style = IOSDialogStyle()

        fun setTitle(title: CharSequence?) = apply { this.title = title }

        fun setSubtitle(subtitle: CharSequence?) = apply { this.subtitle = subtitle }

        fun addAction(
            text: CharSequence,
            destructive: Boolean = false,
            onClick: ((IOSActionSheet) -> Unit)? = null,
        ) = apply { actions += Action(text, destructive, onClick) }

        fun setCancelButton(
            text: CharSequence,
            onClick: ((IOSActionSheet) -> Unit)? = null,
        ) = apply {
            cancelText = text
            onCancelClick = onClick
        }

        fun setCancelable(cancelable: Boolean) = apply { this.cancelable = cancelable }

        fun setTheme(@StyleRes themeResId: Int) = apply { this.themeResId = themeResId }

        fun setLifecycleOwner(owner: LifecycleOwner?) = apply { lifecycleOwner = owner }

        fun setBackgroundBlur(enabled: Boolean) = apply { backgroundBlur = enabled }

        fun setStyle(style: IOSDialogStyle) = apply { this.style = this.style overriddenBy style }

        fun setTitleFont(font: Typeface?) = setStyle(IOSDialogStyle(titleTypeface = font))

        fun setFont(font: Typeface?) =
            setStyle(IOSDialogStyle(subtitleTypeface = font, buttonTypeface = font))

        fun setBlurRadius(radiusDp: Float) = setStyle(IOSDialogStyle(blurRadiusDp = radiusDp))

        fun setDimAmount(amount: Float) = setStyle(IOSDialogStyle(dimAmount = amount))

        fun setAnimation(animation: DialogAnimation) = apply { animationStyle = animation.styleRes }

        fun setAnimation(@StyleRes windowAnimationStyle: Int) = apply { animationStyle = windowAnimationStyle }

        fun setBackgroundColor(@ColorInt color: Int) = apply {
            backgroundDrawable = null
            setStyle(IOSDialogStyle(backgroundColor = color))
        }

        fun setBackgroundDrawable(drawable: Drawable) = apply { backgroundDrawable = drawable }

        fun setOnDismissListener(listener: () -> Unit) = apply { onDismiss = listener }

        fun create(): IOSActionSheet = IOSActionSheet(context, this)

        fun show(): IOSActionSheet = create().also { it.show() }
    }

    private companion object {
        const val TAG = "IOSActionSheet"
    }
}
