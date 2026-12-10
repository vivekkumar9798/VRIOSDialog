package io.github.vivekkumar9798.iosdialog.effects

import androidx.annotation.StyleRes
import io.github.vivekkumar9798.iosdialog.R

enum class DialogAnimation(@StyleRes internal val styleRes: Int) {
    IOS_ALERT(R.style.IOSAlertAnimation),
    FADE(R.style.IOSDialogFadeAnimation),
    SLIDE_UP(R.style.IOSActionSheetAnimation),
    NONE(R.style.IOSDialogNoAnimation),
}
