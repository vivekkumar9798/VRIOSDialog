package io.github.vivekkumar9798.iosdialog.alert

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.os.Build
import android.text.InputType
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.ColorInt
import androidx.annotation.StyleRes
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.lifecycle.LifecycleOwner
import io.github.vivekkumar9798.iosdialog.R
import io.github.vivekkumar9798.iosdialog.databinding.IosdialogAlertBinding
import io.github.vivekkumar9798.iosdialog.effects.DialogAnimation
import io.github.vivekkumar9798.iosdialog.effects.applyBackdrop
import io.github.vivekkumar9798.iosdialog.lifecycle.DialogLifecycleGuard
import io.github.vivekkumar9798.iosdialog.listener.iOSDialogClickListener
import io.github.vivekkumar9798.iosdialog.style.IOSDialogStyle
import io.github.vivekkumar9798.iosdialog.style.ResolvedStyle
import io.github.vivekkumar9798.iosdialog.theme.withIOSDialogTheme

class iOSDialog(
    context: Context,
    title: String?,
    subtitle: String?,
    private val bold: Boolean,
    font: Typeface?,
    cancelable: Boolean,
    titleFont: Typeface?,
    @StyleRes themeResId: Int = 0,
    lifecycleOwner: LifecycleOwner? = null,
    private var backgroundBlur: Boolean = true,
) {
    private val dialog = Dialog(context.withIOSDialogTheme(themeResId))
    private val themedContext: Context = dialog.context
    private val binding = IosdialogAlertBinding.inflate(LayoutInflater.from(themedContext))
    private var positiveListener: iOSDialogClickListener? = null
    private var negativeListener: iOSDialogClickListener? = null
    private var positiveDestructive = false
    private val extraButtons = mutableListOf<ExtraButton>()
    private val textFields = mutableListOf<EditText>()
    private val inputDividers = mutableListOf<View>()
    private val lifecycleGuard = DialogLifecycleGuard(context, lifecycleOwner) { dismiss() }
    private var style = IOSDialogStyle(
        titleTypeface = titleFont,
        subtitleTypeface = font,
        buttonTypeface = font,
        inputTypeface = font,
    )
    private var resolved = ResolvedStyle(themedContext, style)
    private var customBackground: Drawable? = null
    private var backdropApplied = false
    @StyleRes private var animationStyle = DialogAnimation.IOS_ALERT.styleRes

    init {
        dialog.setContentView(binding.root)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(cancelable)
        dialog.setOnDismissListener { lifecycleGuard.detach() }
        binding.root.clipToOutline = true

        setTitle(title)
        setSubtitle(subtitle)
        binding.positive.setOnClickListener { positiveListener?.onClick(this) }
        binding.negative.setOnClickListener { negativeListener?.onClick(this) }
        applyStyle()
    }

    fun setStyle(style: IOSDialogStyle) {
        this.style = this.style overriddenBy style
        resolved = ResolvedStyle(themedContext, this.style)
        applyStyle()
    }

    fun setPositive(okLabel: String?, listener: iOSDialogClickListener?) {
        positiveListener = listener
        binding.positive.text = okLabel
    }

    fun setNegative(koLabel: String?, listener: iOSDialogClickListener?) {
        if (listener == null) return
        negativeListener = listener
        binding.negative.text = koLabel
    }

    fun setPositiveDestructive(destructive: Boolean) {
        positiveDestructive = destructive
        applyStyle()
    }

    fun setAnimation(animation: DialogAnimation) {
        animationStyle = animation.styleRes
    }

    fun setAnimation(@StyleRes windowAnimationStyle: Int) {
        animationStyle = windowAnimationStyle
    }

    fun setBackgroundColor(@ColorInt color: Int) {
        customBackground = null
        setStyle(IOSDialogStyle(backgroundColor = color))
    }

    fun setBackgroundDrawable(drawable: Drawable) {
        customBackground = drawable
        binding.root.background = drawable
    }

    fun setBackgroundBlur(enabled: Boolean) {
        backgroundBlur = enabled
    }

    fun setBlurRadius(radiusDp: Float) = setStyle(IOSDialogStyle(blurRadiusDp = radiusDp))

    fun setDimAmount(amount: Float) = setStyle(IOSDialogStyle(dimAmount = amount))

    @JvmOverloads
    fun addButton(label: String, destructive: Boolean = false, listener: iOSDialogClickListener?) {
        extraButtons += ExtraButton(label, destructive, listener)
    }

    @JvmOverloads
    fun addTextField(
        hint: String? = null,
        text: String? = null,
        inputType: Int = InputType.TYPE_CLASS_TEXT,
    ) {
        val field = EditText(themedContext).apply {
            background = null
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                textCursorDrawable = ContextCompat.getDrawable(themedContext, R.drawable.iosdialog_input_cursor)
            }
            isSingleLine = true
            gravity = Gravity.CENTER_VERTICAL or Gravity.START
            this.inputType = inputType
            this.hint = hint
            setText(text)
        }
        if (textFields.isNotEmpty()) {
            val divider = divider()
            inputDividers += divider
            binding.inputGroup.addView(divider)
        }
        binding.inputGroup.addView(
            field,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT),
        )
        binding.inputs.isVisible = true
        textFields += field
        textFields.forEachIndexed { index, editText ->
            val isLast = index == textFields.lastIndex
            editText.imeOptions = if (isLast) EditorInfo.IME_ACTION_DONE else EditorInfo.IME_ACTION_NEXT
            editText.setOnEditorActionListener { _, actionId, _ ->
                if (isLast && actionId == EditorInfo.IME_ACTION_DONE) {
                    positiveListener?.onClick(this)
                    true
                } else {
                    false
                }
            }
        }
        applyStyle()
    }

    @JvmOverloads
    fun getInputText(index: Int = 0): String =
        textFields.getOrNull(index)?.text?.toString().orEmpty()

    fun getInputCount(): Int = textFields.size

    fun setTitle(title: String?) {
        binding.title.text = title
    }

    fun setSubtitle(subtitle: String?) {
        binding.subtitle.text = subtitle
    }

    fun isShowing(): Boolean = dialog.isShowing

    fun show() {
        if (dialog.isShowing) return
        if (!lifecycleGuard.canShow()) {
            Log.w(TAG, "Not showing: the screen is finishing or destroyed")
            return
        }
        renderButtons(stacked = extraButtons.isNotEmpty())
        if (extraButtons.isEmpty() && negativeListener != null) stackIfLabelsWrap()
        dialog.window?.let { window ->
            window.setWindowAnimations(animationStyle)
            if (resolved.widthPx > 0) window.setLayout(resolved.widthPx, ViewGroup.LayoutParams.WRAP_CONTENT)
            if (textFields.isNotEmpty()) {
                window.setSoftInputMode(
                    WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE or
                        WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE,
                )
            }
        }
        if (!backdropApplied) {
            dialog.applyBackdrop(resolved, backgroundBlur)
            backdropApplied = true
        }
        textFields.firstOrNull()?.requestFocus()
        lifecycleGuard.attach()
        try {
            dialog.show()
        } catch (e: Exception) {
            lifecycleGuard.detach()
            Log.w(TAG, "Could not show dialog", e)
        }
    }

    fun dismiss() {
        lifecycleGuard.detach()
        if (!dialog.isShowing) return
        try {
            dialog.dismiss()
        } catch (e: Exception) {
            Log.w(TAG, "Could not dismiss dialog", e)
        }
    }

    private fun applyStyle() {
        val padding = resolved.contentPaddingPx
        binding.root.background = customBackground ?: resolved.cardBackground()
        resolved.styleTitle(binding.title)
        resolved.styleSubtitle(binding.subtitle)
        binding.title.updatePadding(left = padding, top = resolved.titleTopPaddingPx, right = padding)
        binding.subtitle.updatePadding(
            left = padding,
            top = resolved.titleSubtitleSpacingPx,
            right = padding,
            bottom = if (textFields.isEmpty()) resolved.subtitleBottomPaddingPx else resolved.inputTopSpacingPx,
        )
        binding.inputs.updatePadding(left = padding, right = padding, bottom = resolved.inputBottomSpacingPx)
        binding.inputGroup.background = resolved.inputGroupBackground()
        val border = resolved.inputBorderWidthPx
        binding.inputGroup.setPadding(border, border, border, border)
        textFields.forEach { resolved.styleInput(it) }
        val thickness = resolved.dividerThickness()
        inputDividers.forEach {
            resolved.styleDivider(it)
            it.layoutParams = it.layoutParams.apply { height = thickness }
        }
        resolved.styleDivider(binding.topDivider)
        binding.topDivider.layoutParams = binding.topDivider.layoutParams.apply { height = thickness }
        resolved.styleDivider(binding.separator)
        binding.separator.layoutParams = binding.separator.layoutParams.apply { width = thickness }
        resolved.styleButton(binding.positive, positiveDestructive, bold)
        resolved.styleButton(binding.negative, destructive = false, bold = false)
    }

    private fun renderButtons(stacked: Boolean) {
        binding.buttonRow.isVisible = !stacked
        binding.buttonStack.isVisible = stacked
        binding.buttonStack.removeAllViews()
        if (!stacked) {
            val hasNegative = negativeListener != null
            binding.negative.isVisible = hasNegative
            binding.separator.isVisible = hasNegative
            return
        }
        val entries = buildList {
            if (!binding.positive.text.isNullOrEmpty()) {
                add(StackEntry(binding.positive.text, positiveDestructive, bold, positiveListener))
            }
            extraButtons.forEach { add(StackEntry(it.label, it.destructive, false, it.listener)) }
            if (negativeListener != null) {
                add(StackEntry(binding.negative.text, false, false, negativeListener))
            }
        }
        entries.forEachIndexed { index, entry ->
            if (index > 0) binding.buttonStack.addView(divider())
            binding.buttonStack.addView(stackButton(entry))
        }
    }

    private fun stackIfLabelsWrap() {
        val row = binding.buttonRow
        row.viewTreeObserver.addOnPreDrawListener(object : ViewTreeObserver.OnPreDrawListener {
            override fun onPreDraw(): Boolean {
                row.viewTreeObserver.removeOnPreDrawListener(this)
                if (binding.positive.lineCount > 1 || binding.negative.lineCount > 1) {
                    renderButtons(stacked = true)
                    return false
                }
                return true
            }
        })
    }

    private fun stackButton(entry: StackEntry): TextView =
        TextView(themedContext, null, 0, R.style.IOSDialogButton).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
            )
            text = entry.label
            resolved.styleButton(this, entry.destructive, entry.bold)
            setOnClickListener { entry.listener?.onClick(this@iOSDialog) }
        }

    private fun divider() = View(themedContext).apply {
        layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            resolved.dividerThickness(),
        )
        resolved.styleDivider(this)
    }

    private class ExtraButton(
        val label: String,
        val destructive: Boolean,
        val listener: iOSDialogClickListener?,
    )

    private class StackEntry(
        val label: CharSequence,
        val destructive: Boolean,
        val bold: Boolean,
        val listener: iOSDialogClickListener?,
    )

    private companion object {
        const val TAG = "iOSDialog"
    }
}
