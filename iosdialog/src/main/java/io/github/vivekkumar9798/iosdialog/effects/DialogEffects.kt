package io.github.vivekkumar9798.iosdialog.effects

import android.app.Dialog
import android.graphics.drawable.Drawable
import android.os.Build
import android.view.View
import android.view.WindowManager
import androidx.annotation.RequiresApi
import io.github.vivekkumar9798.iosdialog.style.ResolvedStyle
import java.util.function.Consumer

internal fun Dialog.applyBackdrop(style: ResolvedStyle, blurEnabled: Boolean) {
    val window = window ?: return
    style.dimAmount?.let { window.setDimAmount(it.coerceIn(0f, 1f)) }
    if (!blurEnabled || style.blurRadiusPx <= 0 || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
    BlurBinding(this, style.blurRadiusPx, (style.dimAmount ?: style.blurDimAmount).coerceIn(0f, 1f)).bind()
}

internal fun Drawable.copy(): Drawable = constantState?.newDrawable()?.mutate() ?: this

@RequiresApi(Build.VERSION_CODES.S)
private class BlurBinding(
    private val dialog: Dialog,
    private val radiusPx: Int,
    private val blurDimAmount: Float,
) : View.OnAttachStateChangeListener {

    private val window = requireNotNull(dialog.window)
    private val windowManager = dialog.context.getSystemService(WindowManager::class.java)
    private val fallbackDimAmount = window.attributes.dimAmount
    private val listener = Consumer<Boolean> { enabled -> update(enabled) }

    fun bind() {
        window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
        window.decorView.addOnAttachStateChangeListener(this)
        if (window.decorView.isAttachedToWindow) onViewAttachedToWindow(window.decorView)
    }

    override fun onViewAttachedToWindow(view: View) {
        windowManager.addCrossWindowBlurEnabledListener(dialog.context.mainExecutor, listener)
    }

    override fun onViewDetachedFromWindow(view: View) {
        windowManager.removeCrossWindowBlurEnabledListener(listener)
    }

    private fun update(enabled: Boolean) {
        window.attributes = window.attributes.apply {
            blurBehindRadius = if (enabled) radiusPx else 0
        }
        window.setDimAmount(if (enabled) blurDimAmount else fallbackDimAmount)
    }
}
