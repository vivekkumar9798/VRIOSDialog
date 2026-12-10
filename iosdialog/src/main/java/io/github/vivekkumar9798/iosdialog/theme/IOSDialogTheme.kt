package io.github.vivekkumar9798.iosdialog.theme

import android.content.Context
import android.util.TypedValue
import android.view.ContextThemeWrapper
import androidx.annotation.AttrRes
import androidx.annotation.ColorInt
import androidx.annotation.StyleRes
import io.github.vivekkumar9798.iosdialog.R

internal fun Context.withIOSDialogTheme(@StyleRes override: Int = 0): Context {
    var themed: Context = ContextThemeWrapper(this, R.style.ThemeOverlay_IOSDialog)
    val appTheme = TypedValue()
    if (theme.resolveAttribute(R.attr.iosDialogTheme, appTheme, true) && appTheme.resourceId != 0) {
        themed = ContextThemeWrapper(themed, appTheme.resourceId)
    }
    if (override != 0) themed = ContextThemeWrapper(themed, override)
    return themed
}

internal fun Context.resolveDimensionPixelSize(@AttrRes attr: Int): Int {
    val array = obtainStyledAttributes(intArrayOf(attr))
    try {
        return array.getDimensionPixelSize(0, 0)
    } finally {
        array.recycle()
    }
}

internal fun Context.resolveDimension(@AttrRes attr: Int): Float {
    val array = obtainStyledAttributes(intArrayOf(attr))
    try {
        return array.getDimension(0, 0f)
    } finally {
        array.recycle()
    }
}

internal fun Context.resolveFloat(@AttrRes attr: Int, default: Float): Float {
    val array = obtainStyledAttributes(intArrayOf(attr))
    try {
        return array.getFloat(0, default)
    } finally {
        array.recycle()
    }
}

@ColorInt
internal fun Context.resolveColor(@AttrRes attr: Int): Int {
    val array = obtainStyledAttributes(intArrayOf(attr))
    try {
        return array.getColor(0, 0)
    } finally {
        array.recycle()
    }
}
