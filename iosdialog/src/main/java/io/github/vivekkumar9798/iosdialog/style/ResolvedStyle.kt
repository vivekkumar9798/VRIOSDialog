package io.github.vivekkumar9798.iosdialog.style

import android.content.Context
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.View
import android.widget.EditText
import android.widget.TextView
import io.github.vivekkumar9798.iosdialog.R
import io.github.vivekkumar9798.iosdialog.theme.resolveColor
import io.github.vivekkumar9798.iosdialog.theme.resolveDimension
import io.github.vivekkumar9798.iosdialog.theme.resolveFloat

internal class ResolvedStyle(context: Context, style: IOSDialogStyle) {
    private val metrics = context.resources.displayMetrics

    val backgroundColor = style.backgroundColor ?: context.resolveColor(R.attr.iosDialogBackgroundColor)
    val titleColor = style.titleColor ?: context.resolveColor(R.attr.iosDialogTitleColor)
    val subtitleColor = style.subtitleColor ?: context.resolveColor(R.attr.iosDialogSubtitleColor)
    val buttonColor = style.buttonColor ?: context.resolveColor(R.attr.iosDialogButtonColor)
    val destructiveColor = style.destructiveColor ?: context.resolveColor(R.attr.iosDialogDestructiveColor)
    val dividerColor = style.dividerColor ?: context.resolveColor(R.attr.iosDialogDividerColor)
    val inputBackgroundColor =
        style.inputBackgroundColor ?: context.resolveColor(R.attr.iosDialogInputBackgroundColor)
    val inputTextColor = style.inputTextColor ?: context.resolveColor(R.attr.iosDialogInputTextColor)
    val inputHintColor = style.inputHintColor ?: context.resolveColor(R.attr.iosDialogInputHintColor)

    val cornerRadiusPx = style.cornerRadiusDp?.dp() ?: context.resolveDimension(R.attr.iosDialogCornerRadius)
    val inputCornerRadiusPx =
        style.inputCornerRadiusDp?.dp() ?: context.resolveDimension(R.attr.iosDialogInputCornerRadius)
    val titleTextSizePx = style.titleTextSizeSp?.sp() ?: context.resolveDimension(R.attr.iosDialogTitleTextSize)
    val subtitleTextSizePx =
        style.subtitleTextSizeSp?.sp() ?: context.resolveDimension(R.attr.iosDialogSubtitleTextSize)
    val buttonTextSizePx = style.buttonTextSizeSp?.sp() ?: context.resolveDimension(R.attr.iosDialogButtonTextSize)
    val inputTextSizePx = style.inputTextSizeSp?.sp() ?: context.resolveDimension(R.attr.iosDialogInputTextSize)
    val buttonHeightPx = (style.buttonHeightDp?.dp() ?: context.resolveDimension(R.attr.iosDialogButtonHeight)).toInt()
    val inputHeightPx = (style.inputHeightDp?.dp() ?: context.resolveDimension(R.attr.iosDialogInputHeight)).toInt()
    val contentPaddingPx =
        (style.contentPaddingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogContentPadding)).toInt()
    val widthPx = (style.widthDp?.dp() ?: context.resolveDimension(R.attr.iosDialogWidth)).toInt()
    val sheetMaxWidthPx =
        (style.sheetMaxWidthDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSheetMaxWidth)).toInt()
    val sheetMarginPx = (style.sheetMarginDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSheetMargin)).toInt()

    val titleTypeface: Typeface? = style.titleTypeface
    val subtitleTypeface: Typeface? = style.subtitleTypeface
    val buttonTypeface: Typeface? = style.buttonTypeface
    val inputTypeface: Typeface? = style.inputTypeface

    val dimAmount: Float? = style.dimAmount ?: context.resolveFloat(R.attr.iosDialogDimAmount, UNSET).takeIf { it >= 0f }
    val blurRadiusPx = (style.blurRadiusDp?.dp() ?: context.resolveDimension(R.attr.iosDialogBlurRadius)).toInt()
    val blurDimAmount = style.blurDimAmount ?: context.resolveFloat(R.attr.iosDialogBlurDimAmount, DEFAULT_BLUR_DIM)

    val titleTopPaddingPx = (style.titleTopPaddingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogTitleTopPadding)).toInt()
    val titleSubtitleSpacingPx = (style.titleSubtitleSpacingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogTitleSubtitleSpacing)).toInt()
    val subtitleBottomPaddingPx = (style.subtitleBottomPaddingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSubtitleBottomPadding)).toInt()
    val subtitleLineSpacingPx = (style.subtitleLineSpacingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSubtitleLineSpacing)).toInt()
    val buttonHorizontalPaddingPx = (style.buttonHorizontalPaddingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogButtonHorizontalPadding)).toInt()
    val dividerThicknessPx = maxOf(1, (style.dividerThicknessDp?.dp() ?: context.resolveDimension(R.attr.iosDialogDividerThickness)).toInt())
    val inputHorizontalPaddingPx = (style.inputHorizontalPaddingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogInputHorizontalPadding)).toInt()
    val inputTopSpacingPx = (style.inputTopSpacingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogInputTopSpacing)).toInt()
    val inputBottomSpacingPx = (style.inputBottomSpacingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogInputBottomSpacing)).toInt()
    val inputBorderWidthPx = maxOf(0, (style.inputBorderWidthDp?.dp() ?: context.resolveDimension(R.attr.iosDialogInputBorderWidth)).toInt())
    val sheetHeaderVerticalPaddingPx = (style.sheetHeaderVerticalPaddingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSheetHeaderVerticalPadding)).toInt()
    val sheetTitleSubtitleSpacingPx = (style.sheetTitleSubtitleSpacingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSheetTitleSubtitleSpacing)).toInt()
    val sheetCancelSpacingPx = (style.sheetCancelSpacingDp?.dp() ?: context.resolveDimension(R.attr.iosDialogSheetCancelSpacing)).toInt()

    fun cardBackground(): Drawable = GradientDrawable().apply {
        setColor(backgroundColor)
        cornerRadius = cornerRadiusPx
    }

    fun inputGroupBackground(): Drawable = GradientDrawable().apply {
        setColor(inputBackgroundColor)
        setStroke(inputBorderWidthPx, dividerColor)
        cornerRadius = inputCornerRadiusPx
    }

    fun styleTitle(view: TextView) {
        view.setTextColor(titleColor)
        view.setTextSize(TypedValue.COMPLEX_UNIT_PX, titleTextSizePx)
        view.setTypeface(titleTypeface, Typeface.BOLD)
    }

    fun styleSubtitle(view: TextView) {
        view.setTextColor(subtitleColor)
        view.setTextSize(TypedValue.COMPLEX_UNIT_PX, subtitleTextSizePx)
        view.setTypeface(subtitleTypeface, Typeface.NORMAL)
        view.setLineSpacing(subtitleLineSpacingPx.toFloat(), 1f)
    }

    fun styleButton(view: TextView, destructive: Boolean, bold: Boolean) {
        view.setTextColor(if (destructive) destructiveColor else buttonColor)
        view.setTextSize(TypedValue.COMPLEX_UNIT_PX, buttonTextSizePx)
        view.setTypeface(buttonTypeface, if (bold) Typeface.BOLD else Typeface.NORMAL)
        view.minHeight = buttonHeightPx
        view.minimumHeight = buttonHeightPx
        view.setPadding(buttonHorizontalPaddingPx, view.paddingTop, buttonHorizontalPaddingPx, view.paddingBottom)
    }

    fun styleInput(view: EditText) {
        view.setTextColor(inputTextColor)
        view.setHintTextColor(inputHintColor)
        view.setTextSize(TypedValue.COMPLEX_UNIT_PX, inputTextSizePx)
        inputTypeface?.let { view.typeface = it }
        view.minHeight = inputHeightPx
        view.minimumHeight = inputHeightPx
        view.setPadding(inputHorizontalPaddingPx, 0, inputHorizontalPaddingPx, 0)
    }

    fun styleDivider(view: View) {
        view.setBackgroundColor(dividerColor)
    }

    fun dividerThickness(): Int = dividerThicknessPx

    private fun Float.dp(): Float = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this, metrics)

    private fun Float.sp(): Float = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, this, metrics)

    private companion object {
        const val UNSET = -1f
        const val DEFAULT_BLUR_DIM = 0.25f
    }
}
