package io.github.vivekkumar9798.iosdialog.alert

import android.content.Context
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.text.InputType
import androidx.annotation.ColorInt
import androidx.annotation.StyleRes
import androidx.lifecycle.LifecycleOwner
import io.github.vivekkumar9798.iosdialog.effects.DialogAnimation
import io.github.vivekkumar9798.iosdialog.listener.iOSDialogClickListener
import io.github.vivekkumar9798.iosdialog.style.IOSDialogStyle

class iOSDialogBuilder(private val context: Context) {
    private var title: String? = null
    private var subtitle: String? = null
    private var bold = false
    private var cancelable = false
    private var font: Typeface? = null
    private var titleFont: Typeface? = null
    private var okLabel: String? = null
    private var koLabel: String? = null
    private var positiveListener: iOSDialogClickListener? = null
    private var negativeListener: iOSDialogClickListener? = null
    @StyleRes private var themeResId = 0
    private var lifecycleOwner: LifecycleOwner? = null
    private var positiveDestructive = false
    private var backgroundBlur = true
    private var animation: DialogAnimation? = null
    @StyleRes private var animationStyle = 0
    @ColorInt private var backgroundColor: Int? = null
    private var backgroundDrawable: Drawable? = null
    private var style = IOSDialogStyle()
    private val extraButtons = mutableListOf<Triple<String, Boolean, iOSDialogClickListener?>>()
    private val textFields = mutableListOf<Triple<String?, String?, Int>>()

    fun setTitle(title: String?) = apply { this.title = title }

    fun setSubtitle(subtitle: String?) = apply { this.subtitle = subtitle }

    fun setBoldPositiveLabel(bold: Boolean) = apply { this.bold = bold }

    fun setFont(font: Typeface?) = apply { this.font = font }

    fun setTitleFont(font: Typeface?) = apply { this.titleFont = font }

    fun setTheme(@StyleRes themeResId: Int) = apply { this.themeResId = themeResId }

    fun setLifecycleOwner(owner: LifecycleOwner?) = apply { this.lifecycleOwner = owner }

    fun setCancelable(cancelable: Boolean) = apply { this.cancelable = cancelable }

    fun setNegativeListener(koLabel: String?, listener: iOSDialogClickListener?) = apply {
        this.koLabel = koLabel
        this.negativeListener = listener
    }

    fun setPositiveListener(okLabel: String?, listener: iOSDialogClickListener?) = apply {
        this.okLabel = okLabel
        this.positiveListener = listener
    }

    fun setBackgroundBlur(enabled: Boolean) = apply { backgroundBlur = enabled }

    fun setStyle(style: IOSDialogStyle) = apply { this.style = this.style overriddenBy style }

    fun setBlurRadius(radiusDp: Float) = setStyle(IOSDialogStyle(blurRadiusDp = radiusDp))

    fun setDimAmount(amount: Float) = setStyle(IOSDialogStyle(dimAmount = amount))

    fun setAnimation(animation: DialogAnimation) = apply {
        this.animation = animation
        animationStyle = 0
    }

    fun setAnimation(@StyleRes windowAnimationStyle: Int) = apply {
        animationStyle = windowAnimationStyle
        animation = null
    }

    fun setBackgroundColor(@ColorInt color: Int) = apply {
        backgroundColor = color
        backgroundDrawable = null
    }

    fun setBackgroundDrawable(drawable: Drawable) = apply {
        backgroundDrawable = drawable
        backgroundColor = null
    }

    fun setPositiveDestructive(destructive: Boolean) = apply { positiveDestructive = destructive }

    @JvmOverloads
    fun addButton(label: String, destructive: Boolean = false, listener: iOSDialogClickListener?) = apply {
        extraButtons += Triple(label, destructive, listener)
    }

    @JvmOverloads
    fun addTextField(
        hint: String? = null,
        text: String? = null,
        inputType: Int = InputType.TYPE_CLASS_TEXT,
    ) = apply { textFields += Triple(hint, text, inputType) }

    fun build(): iOSDialog =
        iOSDialog(context, title, subtitle, bold, font, cancelable, titleFont, themeResId, lifecycleOwner, backgroundBlur).apply {
            setNegative(koLabel, negativeListener)
            setPositive(okLabel, positiveListener)
            setPositiveDestructive(positiveDestructive)
            extraButtons.forEach { (label, destructive, listener) -> addButton(label, destructive, listener) }
            textFields.forEach { (hint, text, inputType) -> addTextField(hint, text, inputType) }
            animation?.let { setAnimation(it) }
            if (animationStyle != 0) setAnimation(animationStyle)
            backgroundColor?.let { setBackgroundColor(it) }
            backgroundDrawable?.let { setBackgroundDrawable(it) }
            setStyle(style)
        }
}
