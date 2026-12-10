package io.github.vivekkumar9798.vriosdialog

import android.content.res.Configuration
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import io.github.vivekkumar9798.iosdialog.actionsheet.IOSActionSheet
import io.github.vivekkumar9798.iosdialog.alert.iOSDialogBuilder
import io.github.vivekkumar9798.iosdialog.effects.DialogAnimation
import io.github.vivekkumar9798.iosdialog.style.IOSDialogStyle
import io.github.vivekkumar9798.vriosdialog.constants.AppText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        button(R.id.showDialogButton, AppText.Buttons.SHOW_DIALOG) { showDeleteDialog() }
        button(R.id.showActionSheetButton, AppText.Buttons.SHOW_ACTION_SHEET) { showPhotoSheet() }
        button(R.id.showThemedDialogButton, AppText.Buttons.SHOW_THEMED_DIALOG) { showThemedDialog() }
        button(R.id.showMultiButtonDialogButton, AppText.Buttons.SHOW_MULTI_BUTTON_DIALOG) { showMultiButtonDialog() }
        button(R.id.showTextInputDialogButton, AppText.Buttons.SHOW_TEXT_INPUT_DIALOG) { showTextInputDialog() }
        button(R.id.showRenameDialogButton, AppText.Buttons.SHOW_RENAME_DIALOG) { showRenameDialog() }
        button(R.id.showLongLabelsDialogButton, AppText.Buttons.SHOW_LONG_LABELS_DIALOG) { showLongLabelsDialog() }
        button(R.id.showCustomEffectsDialogButton, AppText.Buttons.SHOW_CUSTOM_EFFECTS_DIALOG) { showCustomEffectsDialog() }
        button(R.id.toggleDarkModeButton, AppText.Buttons.TOGGLE_DARK_MODE) { toggleDarkMode() }
    }

    private fun showDeleteDialog() {
        iOSDialogBuilder(this)
            .setTitle(getString(R.string.app_name))
            .setSubtitle(AppText.DeletePhoto.SUBTITLE)
            .setBoldPositiveLabel(true)
            .setCancelable(false)
            .setNegativeListener(AppText.Common.CANCEL) { dialog -> dialog.dismiss() }
            .setPositiveListener(AppText.DeletePhoto.CONFIRM) { dialog ->
                dialog.dismiss()
                toast(AppText.DeletePhoto.DONE)
            }
            .build()
            .show()
    }

    private fun showPhotoSheet() {
        IOSActionSheet.Builder(this)
            .setTitle(AppText.ProfilePhoto.TITLE)
            .setSubtitle(AppText.ProfilePhoto.SUBTITLE)
            .addAction(AppText.ProfilePhoto.TAKE_PHOTO) { toast(AppText.ProfilePhoto.TAKE_PHOTO) }
            .addAction(AppText.ProfilePhoto.CHOOSE_FROM_LIBRARY) {
                toast(AppText.ProfilePhoto.CHOOSE_FROM_LIBRARY)
            }
            .addAction(AppText.ProfilePhoto.REMOVE_PHOTO, destructive = true) {
                toast(AppText.ProfilePhoto.REMOVE_PHOTO)
            }
            .setCancelButton(AppText.Common.CANCEL)
            .show()
    }

    private fun showThemedDialog() {
        iOSDialogBuilder(this)
            .setTitle(AppText.CustomTheme.TITLE)
            .setSubtitle(AppText.CustomTheme.SUBTITLE)
            .setBoldPositiveLabel(true)
            .setTheme(R.style.ThemeOverlay_VRIOSDialog_IOSDialog_Brand)
            .setPositiveListener(AppText.Common.OK) { dialog -> dialog.dismiss() }
            .build()
            .show()
    }

    private fun showMultiButtonDialog() {
        iOSDialogBuilder(this)
            .setTitle(AppText.SaveChanges.TITLE)
            .setSubtitle(AppText.SaveChanges.SUBTITLE)
            .setBoldPositiveLabel(true)
            .setPositiveListener(AppText.SaveChanges.SAVE) { dialog ->
                dialog.dismiss()
                toast(AppText.SaveChanges.SAVE)
            }
            .addButton(AppText.SaveChanges.SAVE_AS_COPY) { dialog ->
                dialog.dismiss()
                toast(AppText.SaveChanges.SAVE_AS_COPY)
            }
            .addButton(AppText.SaveChanges.DISCARD, destructive = true) { dialog ->
                dialog.dismiss()
                toast(AppText.SaveChanges.DISCARD)
            }
            .setNegativeListener(AppText.Common.CANCEL) { dialog -> dialog.dismiss() }
            .build()
            .show()
    }

    private fun showTextInputDialog() {
        iOSDialogBuilder(this)
            .setTitle(AppText.SignIn.TITLE)
            .setSubtitle(AppText.SignIn.SUBTITLE)
            .setBoldPositiveLabel(true)
            .addTextField(hint = AppText.SignIn.USERNAME_HINT)
            .addTextField(
                hint = AppText.SignIn.PASSWORD_HINT,
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD,
            )
            .setNegativeListener(AppText.Common.CANCEL) { dialog -> dialog.dismiss() }
            .setPositiveListener(AppText.SignIn.CONFIRM) { dialog ->
                val username = dialog.getInputText(0).trim()
                val password = dialog.getInputText(1)
                if (username.isEmpty() || password.isEmpty()) {
                    toast(AppText.SignIn.MISSING_FIELDS)
                    return@setPositiveListener
                }
                dialog.dismiss()
                toast(AppText.SignIn.SIGNED_IN_AS.format(username))
            }
            .build()
            .show()
    }

    private fun showRenameDialog() {
        iOSDialogBuilder(this)
            .setTitle(AppText.Rename.TITLE)
            .setSubtitle(AppText.Rename.SUBTITLE)
            .setBoldPositiveLabel(true)
            .addTextField(hint = AppText.Rename.HINT, text = AppText.Rename.CURRENT_NAME)
            .setNegativeListener(AppText.Common.CANCEL) { dialog -> dialog.dismiss() }
            .setPositiveListener(AppText.Rename.CONFIRM) { dialog ->
                val name = dialog.getInputText().trim()
                if (name.isEmpty()) return@setPositiveListener
                dialog.dismiss()
                toast(AppText.Rename.RENAMED_TO.format(name))
            }
            .build()
            .show()
    }

    private fun showLongLabelsDialog() {
        iOSDialogBuilder(this)
            .setTitle(AppText.LongLabels.TITLE)
            .setSubtitle(AppText.LongLabels.SUBTITLE)
            .setBoldPositiveLabel(true)
            .setNegativeListener(AppText.LongLabels.DENY) { dialog -> dialog.dismiss() }
            .setPositiveListener(AppText.LongLabels.ALLOW) { dialog -> dialog.dismiss() }
            .build()
            .show()
    }

    private fun showCustomEffectsDialog() {
        val background = ContextCompat.getDrawable(this, R.drawable.demo_dialog_gradient) ?: return
        iOSDialogBuilder(this)
            .setTitle(AppText.CustomEffects.TITLE)
            .setSubtitle(AppText.CustomEffects.SUBTITLE)
            .setBoldPositiveLabel(true)
            .setAnimation(DialogAnimation.FADE)
            .setBackgroundDrawable(background)
            .setBlurRadius(40f)
            .setDimAmount(0.1f)
            .setStyle(
                IOSDialogStyle(
                    titleTextSizeSp = 20f,
                    titleColor = ContextCompat.getColor(this, R.color.brand_purple),
                    buttonColor = ContextCompat.getColor(this, R.color.brand_purple),
                    buttonTextSizeSp = 18f,
                    buttonHeightDp = 56f,
                    widthDp = 300f,
                    titleTopPaddingDp = 24f,
                    titleSubtitleSpacingDp = 8f,
                    subtitleBottomPaddingDp = 24f,
                    contentPaddingDp = 24f,
                ),
            )
            .setPositiveListener(AppText.Common.OK) { dialog -> dialog.dismiss() }
            .build()
            .show()
    }

    private fun toggleDarkMode() {
        val isDark = (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        AppCompatDelegate.setDefaultNightMode(
            if (isDark) AppCompatDelegate.MODE_NIGHT_NO else AppCompatDelegate.MODE_NIGHT_YES,
        )
    }

    private fun button(id: Int, label: String, onClick: () -> Unit) {
        findViewById<Button>(id).apply {
            text = label
            setOnClickListener { onClick() }
        }
    }

    private fun toast(text: String) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
}
