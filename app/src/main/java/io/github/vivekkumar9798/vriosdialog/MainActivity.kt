package io.github.vivekkumar9798.vriosdialog

import android.content.res.Configuration
import android.os.Bundle
import android.text.InputType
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
import io.github.vivekkumar9798.vriosdialog.databinding.ActivityMainBinding
import io.github.vivekkumar9798.vriosdialog.home.HomeRenderer
import io.github.vivekkumar9798.vriosdialog.home.HomeRow
import io.github.vivekkumar9798.vriosdialog.home.HomeSection

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.appTitle.text = AppText.Home.TITLE
        binding.versionBadge.text = AppText.Home.VERSION
        binding.appTagline.text = AppText.Home.TAGLINE
        binding.footer.text = AppText.Home.FOOTER
        HomeRenderer(binding.sections).render(homeSections())
    }

    private fun homeSections(): List<HomeSection> = listOf(
        HomeSection(
            AppText.Sections.ALERTS,
            listOf(
                HomeRow.Action(AppText.Rows.BASIC_ALERT, AppText.Rows.BASIC_ALERT_INFO, R.drawable.ic_home_delete, R.color.tile_red) { showDeleteDialog() },
                HomeRow.Action(AppText.Rows.MULTI_BUTTONS, AppText.Rows.MULTI_BUTTONS_INFO, R.drawable.ic_home_stack, R.color.tile_orange) { showMultiButtonDialog() },
                HomeRow.Action(AppText.Rows.LONG_LABELS, AppText.Rows.LONG_LABELS_INFO, R.drawable.ic_home_text, R.color.tile_teal) { showLongLabelsDialog() },
            ),
        ),
        HomeSection(
            AppText.Sections.TEXT_INPUT,
            listOf(
                HomeRow.Action(AppText.Rows.SIGN_IN, AppText.Rows.SIGN_IN_INFO, R.drawable.ic_home_person, R.color.tile_blue) { showTextInputDialog() },
                HomeRow.Action(AppText.Rows.RENAME, AppText.Rows.RENAME_INFO, R.drawable.ic_home_edit, R.color.tile_green) { showRenameDialog() },
            ),
        ),
        HomeSection(
            AppText.Sections.ACTION_SHEET,
            listOf(
                HomeRow.Action(AppText.Rows.ACTION_SHEET, AppText.Rows.ACTION_SHEET_INFO, R.drawable.ic_home_list, R.color.tile_indigo) { showPhotoSheet() },
            ),
        ),
        HomeSection(
            AppText.Sections.CUSTOMIZATION,
            listOf(
                HomeRow.Action(AppText.Rows.CUSTOM_THEME, AppText.Rows.CUSTOM_THEME_INFO, R.drawable.ic_home_palette, R.color.tile_purple) { showThemedDialog() },
                HomeRow.Action(AppText.Rows.CUSTOM_STYLE, AppText.Rows.CUSTOM_STYLE_INFO, R.drawable.ic_home_sparkle, R.color.tile_pink) { showCustomEffectsDialog() },
            ),
        ),
        HomeSection(
            AppText.Sections.APPEARANCE,
            listOf(
                HomeRow.Toggle(AppText.Rows.DARK_MODE, AppText.Rows.DARK_MODE_INFO, R.drawable.ic_home_moon, R.color.tile_gray, isDarkMode()) { setDarkMode(it) },
            ),
        ),
    )

    private fun showDeleteDialog() {
        iOSDialogBuilder(this)
            .setTitle(AppText.DeletePhoto.TITLE)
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

    private fun isDarkMode(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun setDarkMode(enabled: Boolean) {
        if (enabled == isDarkMode()) return
        AppCompatDelegate.setDefaultNightMode(
            if (enabled) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO,
        )
    }

    private fun toast(text: String) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
}
