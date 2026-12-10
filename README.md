# VRIOSDialog

iOS style alert dialogs and action sheets for Android. Pop-in animation, background blur, dark mode, text fields, 3+ buttons, and every color, size and spacing under your control.

[![](https://jitpack.io/v/vivekkumar9798/VRIOSDialog.svg)](https://jitpack.io/#vivekkumar9798/VRIOSDialog)
![minSdk](https://img.shields.io/badge/minSdk-24-brightgreen)
![Kotlin](https://img.shields.io/badge/Kotlin-100%25-7F52FF)
![License](https://img.shields.io/badge/license-MIT-blue)

| Alert | Action sheet | 3+ buttons |
|:---:|:---:|:---:|
| <img src="docs/gifs/alert.gif" width="220"/> | <img src="docs/gifs/action_sheet.gif" width="220"/> | <img src="docs/gifs/multi_buttons.gif" width="220"/> |
| **Text input** | **Dark mode** | **Custom style** |
| <img src="docs/gifs/text_input.gif" width="220"/> | <img src="docs/gifs/dark_mode.gif" width="220"/> | <img src="docs/gifs/custom_style.gif" width="220"/> |

## Features

- iOS alert with title, subtitle and one or two buttons
- 3 or more buttons stack vertically, Cancel at the bottom, destructive buttons in red
- Two buttons stack automatically when a label is too long
- Text fields (one or many, password supported), keyboard opens by itself, Done taps the main button
- iOS action sheet that slides up from the bottom
- iOS pop-in animation and real background blur (Android 12+, falls back to dimming)
- Light and dark mode out of the box
- Every color, font, text size, height, corner radius and spacing can be changed in code or in your theme
- Lifecycle safe: never shows on a closing screen, closes itself when the screen is destroyed
- ViewBinding inside, no extra dependencies beyond AndroidX AppCompat

## Installation

**1.** Add JitPack to `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

**2.** Add the dependency to your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.vivekkumar9798:VRIOSDialog:1.0.0")
}
```

## Quick start

```kotlin
iOSDialogBuilder(this)
    .setTitle("Delete photo?")
    .setSubtitle("This photo will be deleted from all your devices.")
    .setBoldPositiveLabel(true)
    .setNegativeListener("Cancel") { dialog -> dialog.dismiss() }
    .setPositiveListener("Delete") { dialog ->
        dialog.dismiss()
        deletePhoto()
    }
    .build()
    .show()
```

Buttons do not close the dialog by themselves. Call `dialog.dismiss()` when you are done, which lets you keep the dialog open, for example to validate input.

## Alert

<img src="docs/gifs/alert.gif" width="200" align="right"/>

| Method | What it does |
|---|---|
| `setTitle(text)` | Bold title |
| `setSubtitle(text)` | Message under the title |
| `setPositiveListener(label) { }` | Right button |
| `setNegativeListener(label) { }` | Left button, shown only when it has a listener |
| `setBoldPositiveLabel(true)` | Bold right button |
| `setPositiveDestructive(true)` | Red right button |
| `setCancelable(true)` | Tap outside or Back closes it (default `false`) |
| `setFont(typeface)` / `setTitleFont(typeface)` | Custom fonts |

You can keep the dialog and show it again later: `dialog.setSubtitle("New text"); dialog.show()`.

<br clear="right"/>

## 3 or more buttons

<img src="docs/gifs/multi_buttons.gif" width="200" align="right"/>

```kotlin
iOSDialogBuilder(this)
    .setTitle("Save changes?")
    .setSubtitle("You have unsaved changes to this photo.")
    .setBoldPositiveLabel(true)
    .setPositiveListener("Save") { it.dismiss() }
    .addButton("Save as Copy") { it.dismiss() }
    .addButton("Discard Changes", destructive = true) { it.dismiss() }
    .setNegativeListener("Cancel") { it.dismiss() }
    .build()
    .show()
```

Order from top: positive, extra buttons in the order you add them, then Cancel.

<br clear="right"/>

## Text input

<img src="docs/gifs/text_input.gif" width="200" align="right"/>

```kotlin
iOSDialogBuilder(this)
    .setTitle("Sign in")
    .addTextField(hint = "Username")
    .addTextField(
        hint = "Password",
        inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD,
    )
    .setNegativeListener("Cancel") { it.dismiss() }
    .setPositiveListener("Sign In") { dialog ->
        val username = dialog.getInputText(0)
        val password = dialog.getInputText(1)
        dialog.dismiss()
    }
    .build()
    .show()
```

`addTextField(hint, text, inputType)` takes an optional starting text. Read values with `getInputText(index)`.

<br clear="right"/>

## Action sheet

<img src="docs/gifs/action_sheet.gif" width="200" align="right"/>

```kotlin
IOSActionSheet.Builder(this)
    .setTitle("Change profile photo")
    .setSubtitle("Choose where your new photo comes from.")
    .addAction("Take Photo") { openCamera() }
    .addAction("Choose from Library") { openGallery() }
    .addAction("Remove Photo", destructive = true) { removePhoto() }
    .setCancelButton("Cancel")
    .show()
```

Tapping an action closes the sheet. It is cancelable by default.

<br clear="right"/>

## Dark mode

<img src="docs/gifs/dark_mode.gif" width="200" align="right"/>

Nothing to do. Both dialogs follow the app's light or dark mode automatically. To change the dark colors, override the `iosdialog_*` colors in your `values-night/colors.xml`, or use a theme (see below).

<br clear="right"/>

## Animation, background and blur

<img src="docs/gifs/custom_style.gif" width="200" align="right"/>

Available on both `iOSDialogBuilder` and `IOSActionSheet.Builder`:

```kotlin
.setAnimation(DialogAnimation.FADE)          // IOS_ALERT, FADE, SLIDE_UP, NONE
.setAnimation(R.style.MyWindowAnimation)     // your own enter/exit animations
.setBackgroundColor(Color.WHITE)             // keeps the rounded corners
.setBackgroundDrawable(myGradientDrawable)   // any drawable
.setBackgroundBlur(true)                     // blur behind the dialog (Android 12+)
.setBlurRadius(40f)                          // dp
.setDimAmount(0.1f)                          // 0f to 1f
```

A custom animation style looks like this:

```xml
<style name="MyWindowAnimation">
    <item name="android:windowEnterAnimation">@anim/my_enter</item>
    <item name="android:windowExitAnimation">@anim/my_exit</item>
</style>
```

<br clear="right"/>

## Full style control

`setStyle(IOSDialogStyle(...))` works on both builders. Set only what you need; everything else keeps its default.

```kotlin
.setStyle(
    IOSDialogStyle(
        titleColor = Color.parseColor("#6750A4"),
        buttonColor = Color.parseColor("#6750A4"),
        titleTextSizeSp = 20f,
        buttonTextSizeSp = 18f,
        buttonHeightDp = 56f,
        cornerRadiusDp = 24f,
        widthDp = 300f,
        contentPaddingDp = 24f,
        titleSubtitleSpacingDp = 8f,
    ),
)
```

| Group | Properties |
|---|---|
| Colors | `backgroundColor`, `titleColor`, `subtitleColor`, `buttonColor`, `destructiveColor`, `dividerColor`, `inputBackgroundColor`, `inputTextColor`, `inputHintColor` |
| Text | `titleTextSizeSp`, `subtitleTextSizeSp`, `buttonTextSizeSp`, `inputTextSizeSp`, `titleTypeface`, `subtitleTypeface`, `buttonTypeface`, `inputTypeface` |
| Size | `widthDp`, `buttonHeightDp`, `inputHeightDp`, `cornerRadiusDp`, `inputCornerRadiusDp`, `dividerThicknessDp`, `inputBorderWidthDp` |
| Spacing | `contentPaddingDp`, `titleTopPaddingDp`, `titleSubtitleSpacingDp`, `subtitleBottomPaddingDp`, `subtitleLineSpacingDp`, `buttonHorizontalPaddingDp`, `inputHorizontalPaddingDp`, `inputTopSpacingDp`, `inputBottomSpacingDp` |
| Action sheet | `sheetMarginDp`, `sheetMaxWidthDp`, `sheetHeaderVerticalPaddingDp`, `sheetTitleSubtitleSpacingDp`, `sheetCancelSpacingDp` |
| Backdrop | `dimAmount`, `blurRadiusDp`, `blurDimAmount` |

## Theming in XML

Style every dialog in your app at once. Your overlay only needs the attributes you want to change:

```xml
<style name="Theme.MyApp" parent="Theme.Material3.DayNight.NoActionBar">
    <item name="iosDialogTheme">@style/ThemeOverlay.MyApp.IOSDialog</item>
</style>

<style name="ThemeOverlay.MyApp.IOSDialog" parent="">
    <item name="iosDialogButtonColor">@color/brand</item>
    <item name="iosDialogCornerRadius">20dp</item>
    <item name="iosDialogTitleTextSize">18sp</item>
</style>
```

For a single dialog: `.setTheme(R.style.ThemeOverlay_MyApp_IOSDialog)`.

Every `IOSDialogStyle` property has a matching attribute, for example `iosDialogTitleColor`, `iosDialogButtonHeight`, `iosDialogContentPadding`, `iosDialogBlurRadius`. See [`iosdialog_attrs.xml`](iosdialog/src/main/res/values/iosdialog_attrs.xml) for the full list.

## Lifecycle safety

- `show()` does nothing if the Activity is finishing or destroyed, so no crash.
- An open dialog closes itself when its Activity is destroyed (rotation, `finish()`), so no leaked window.
- In a Fragment, tie it to the view: `.setLifecycleOwner(viewLifecycleOwner)`.

## Sample app

The `app` module shows every feature. Open the project in Android Studio and run `app`.

## Requirements

- minSdk 24
- Background blur needs Android 12 (API 31) or newer, older versions use dimming

## License

MIT. See [LICENSE](LICENSE).
