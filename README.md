<div align="center">

<img src="docs/banner.svg" alt="VRIOSDialog" width="100%"/>

<br/>

[![JitPack](https://img.shields.io/jitpack/version/com.github.vivekkumar9798/VRIOSDialog?style=for-the-badge&label=JitPack&color=6750A4)](https://jitpack.io/#vivekkumar9798/VRIOSDialog)
![API](https://img.shields.io/badge/API-24%2B-34C759?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-100%25-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
[![License](https://img.shields.io/badge/License-MIT-007AFF?style=for-the-badge)](LICENSE)
[![Stars](https://img.shields.io/github/stars/vivekkumar9798/VRIOSDialog?style=for-the-badge&color=FF9500)](https://github.com/vivekkumar9798/VRIOSDialog/stargazers)

**Beautiful iOS style alert dialogs and action sheets for Android.**<br/>
Pop-in animation · real background blur · dark mode · text fields · 3+ buttons · every pixel under your control

[Installation](#-installation) ·
[Quick start](#-quick-start) ·
[Recipes](#-recipes) ·
[Customization](#-customization) ·
[API](#-api-reference) ·
[FAQ](#-faq)

</div>

<br/>

## ✨ Showcase

<table>
  <tr>
    <td align="center" rowspan="2" width="34%">
      <img src="docs/demo/home.gif" width="250"/><br/>
      <sub><b>Sample app</b></sub>
    </td>
    <td align="center"><img src="docs/demo/alert.gif" width="180"/><br/><sub><b>Alert</b></sub></td>
    <td align="center"><img src="docs/demo/action_sheet.gif" width="180"/><br/><sub><b>Action sheet</b></sub></td>
    <td align="center"><img src="docs/demo/multi_buttons.gif" width="180"/><br/><sub><b>3+ buttons</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/demo/text_input.gif" width="180"/><br/><sub><b>Text input</b></sub></td>
    <td align="center"><img src="docs/demo/dark_mode.gif" width="180"/><br/><sub><b>Dark mode</b></sub></td>
    <td align="center"><img src="docs/demo/custom_style.gif" width="180"/><br/><sub><b>Custom style</b></sub></td>
  </tr>
</table>

## 🚀 Features

<table>
  <tr>
    <td width="50%" valign="top">

**🍎 Looks like iOS**
- Alert with title, message and buttons
- Action sheet that slides up from the bottom
- Scale and fade pop-in animation
- Real background blur on Android 12+

**🧩 Rich content**
- 3 or more buttons, stacked like iOS
- Two buttons stack automatically when a label is too long
- One or many text fields, password supported
- Destructive (red) buttons and actions

  </td>
    <td width="50%" valign="top">

**🎨 Fully customizable**
- Every color, font, size, corner and spacing
- Per dialog in code with `IOSDialogStyle`
- App wide in XML with theme attributes
- Your own animation and background

**🛡️ Production ready**
- Light and dark mode out of the box
- Lifecycle safe, never leaks a window
- ViewBinding inside, Java friendly alert API
- Tiny: only depends on AndroidX AppCompat

  </td>
  </tr>
</table>

### Why not `AlertDialog`?

| | `AlertDialog` | **VRIOSDialog** |
|---|:---:|:---:|
| iOS look and pop-in animation | ❌ | ✅ |
| Background blur | ❌ | ✅ |
| iOS action sheet | ❌ | ✅ |
| Grouped iOS text fields | ❌ | ✅ |
| Auto stacking for long labels | ❌ | ✅ |
| Change any spacing or size in code | ❌ | ✅ |
| Auto dismiss when the Activity dies | ❌ | ✅ |

## 📦 Installation

**Step 1.** Add JitPack to your repositories:

<details open>
<summary><b>Kotlin DSL</b> (<code>settings.gradle.kts</code>)</summary>

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

</details>

<details>
<summary><b>Groovy</b> (<code>settings.gradle</code>)</summary>

```groovy
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

</details>

**Step 2.** Add the dependency:

```kotlin
dependencies {
    implementation("com.github.vivekkumar9798:VRIOSDialog:1.0.0")
}
```

## ⚡ Quick start

```kotlin
iOSDialogBuilder(this)
    .setTitle("Delete photo?")
    .setSubtitle("This photo will be deleted from all your devices.")
    .setBoldPositiveLabel(true)
    .setPositiveDestructive(true)
    .setNegativeListener("Cancel") { it.dismiss() }
    .setPositiveListener("Delete") { dialog ->
        dialog.dismiss()
        deletePhoto()
    }
    .build()
    .show()
```

<details>
<summary><b>Java</b></summary>

```java
new iOSDialogBuilder(this)
    .setTitle("Delete photo?")
    .setSubtitle("This photo will be deleted from all your devices.")
    .setBoldPositiveLabel(true)
    .setNegativeListener("Cancel", dialog -> dialog.dismiss())
    .setPositiveListener("Delete", dialog -> {
        dialog.dismiss();
        deletePhoto();
    })
    .build()
    .show();
```

</details>

> [!TIP]
> Buttons do not close the dialog by themselves. Call `dialog.dismiss()` when you are done. This lets you keep the dialog open, for example to validate what the user typed.

## 🍳 Recipes

<table>
<tr>
<td width="62%" valign="top">

### 3 or more buttons

```kotlin
iOSDialogBuilder(this)
    .setTitle("Save changes?")
    .setSubtitle("You have unsaved changes.")
    .setBoldPositiveLabel(true)
    .setPositiveListener("Save") { it.dismiss() }
    .addButton("Save as Copy") { it.dismiss() }
    .addButton("Discard", destructive = true) { it.dismiss() }
    .setNegativeListener("Cancel") { it.dismiss() }
    .build()
    .show()
```

Order from top: positive, extra buttons in the order you add them, then Cancel.

</td>
<td align="center" valign="top"><img src="docs/demo/multi_buttons.gif" width="230"/></td>
</tr>

<tr>
<td valign="top">

### Text input

```kotlin
iOSDialogBuilder(this)
    .setTitle("Rename photo")
    .addTextField(hint = "Photo name", text = "IMG_2041")
    .setNegativeListener("Cancel") { it.dismiss() }
    .setPositiveListener("Save") { dialog ->
        val name = dialog.getInputText().trim()
        if (name.isEmpty()) return@setPositiveListener
        dialog.dismiss()
        rename(name)
    }
    .build()
    .show()
```

The keyboard opens by itself, and **Done** taps the main button. Add as many fields as you need, for example a sign in form:

```kotlin
.addTextField(hint = "Username")
.addTextField(
    hint = "Password",
    inputType = InputType.TYPE_CLASS_TEXT or
        InputType.TYPE_TEXT_VARIATION_PASSWORD,
)
```

Then read them with `getInputText(0)` and `getInputText(1)`.

</td>
<td align="center" valign="top"><img src="docs/demo/text_input.gif" width="230"/></td>
</tr>

<tr>
<td valign="top">

### Action sheet

```kotlin
IOSActionSheet.Builder(this)
    .setTitle("Change profile photo")
    .setSubtitle("Choose where your photo comes from.")
    .addAction("Take Photo") { openCamera() }
    .addAction("Choose from Library") { openGallery() }
    .addAction("Remove Photo", destructive = true) { remove() }
    .setCancelButton("Cancel")
    .show()
```

Tapping an action closes the sheet. It is cancelable by default.

</td>
<td align="center" valign="top"><img src="docs/demo/action_sheet.gif" width="230"/></td>
</tr>

<tr>
<td valign="top">

### Dark mode

Nothing to do. Both dialogs follow the app's light or dark mode automatically.

To change the dark colors, override the `iosdialog_*` colors in `values-night/colors.xml`, or point a theme at your own colors (see [Theming in XML](#theming-in-xml)).

</td>
<td align="center" valign="top"><img src="docs/demo/dark_mode.gif" width="230"/></td>
</tr>
</table>

## 🎨 Customization

<table>
<tr>
<td width="62%" valign="top">

### Animation, background and blur

Works on both `iOSDialogBuilder` and `IOSActionSheet.Builder`:

```kotlin
.setAnimation(DialogAnimation.FADE)
.setAnimation(R.style.MyWindowAnimation)
.setBackgroundColor(Color.WHITE)
.setBackgroundDrawable(myGradient)
.setBackgroundBlur(true)
.setBlurRadius(40f)
.setDimAmount(0.1f)
```

Built in animations: `IOS_ALERT`, `FADE`, `SLIDE_UP`, `NONE`.

</td>
<td align="center" valign="top"><img src="docs/demo/custom_style.gif" width="230"/></td>
</tr>
</table>

<details>
<summary><b>Use your own animation</b></summary>

```xml
<style name="MyWindowAnimation">
    <item name="android:windowEnterAnimation">@anim/my_enter</item>
    <item name="android:windowExitAnimation">@anim/my_exit</item>
</style>
```

```kotlin
.setAnimation(R.style.MyWindowAnimation)
```

</details>

### Style everything in code

`setStyle(IOSDialogStyle(...))` works on both builders. Set only what you need; everything else keeps its default.

```kotlin
.setStyle(
    IOSDialogStyle(
        titleColor = Color.parseColor("#6750A4"),
        buttonColor = Color.parseColor("#6750A4"),
        titleTextSizeSp = 20f,
        buttonHeightDp = 56f,
        cornerRadiusDp = 24f,
        widthDp = 300f,
        contentPaddingDp = 24f,
        titleSubtitleSpacingDp = 8f,
    ),
)
```

<details>
<summary><b>All <code>IOSDialogStyle</code> properties</b></summary>

| Group | Properties |
|---|---|
| 🎨 Colors | `backgroundColor` `titleColor` `subtitleColor` `buttonColor` `destructiveColor` `dividerColor` `inputBackgroundColor` `inputTextColor` `inputHintColor` |
| 🔤 Text | `titleTextSizeSp` `subtitleTextSizeSp` `buttonTextSizeSp` `inputTextSizeSp` `titleTypeface` `subtitleTypeface` `buttonTypeface` `inputTypeface` |
| 📐 Size | `widthDp` `buttonHeightDp` `inputHeightDp` `cornerRadiusDp` `inputCornerRadiusDp` `dividerThicknessDp` `inputBorderWidthDp` |
| ↔️ Spacing | `contentPaddingDp` `titleTopPaddingDp` `titleSubtitleSpacingDp` `subtitleBottomPaddingDp` `subtitleLineSpacingDp` `buttonHorizontalPaddingDp` `inputHorizontalPaddingDp` `inputTopSpacingDp` `inputBottomSpacingDp` |
| 📋 Action sheet | `sheetMarginDp` `sheetMaxWidthDp` `sheetHeaderVerticalPaddingDp` `sheetTitleSubtitleSpacingDp` `sheetCancelSpacingDp` |
| 🌫️ Backdrop | `dimAmount` `blurRadiusDp` `blurDimAmount` |

</details>

### Theming in XML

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

Every `IOSDialogStyle` property has a matching attribute, like `iosDialogTitleColor`, `iosDialogButtonHeight` or `iosDialogBlurRadius`. See [`iosdialog_attrs.xml`](iosdialog/src/main/res/values/iosdialog_attrs.xml) for the full list.

> [!NOTE]
> **Priority:** `setStyle()` › `setTheme()` › app `iosDialogTheme` › library defaults.

## 🛡️ Lifecycle safety

- `show()` does nothing when the Activity is finishing or destroyed, so no crash.
- An open dialog closes itself when its Activity is destroyed (rotation, `finish()`), so no leaked window.
- In a Fragment, tie it to the view lifecycle:

```kotlin
.setLifecycleOwner(viewLifecycleOwner)
```

## 📖 API reference

<details>
<summary><b><code>iOSDialogBuilder</code></b></summary>

| Method | Description |
|---|---|
| `setTitle(String?)` | Bold title |
| `setSubtitle(String?)` | Message under the title |
| `setPositiveListener(label, listener)` | Main (right) button |
| `setNegativeListener(label, listener)` | Cancel (left) button, shown only when it has a listener |
| `setBoldPositiveLabel(Boolean)` | Bold main button |
| `setPositiveDestructive(Boolean)` | Red main button |
| `addButton(label, destructive, listener)` | Extra button, switches to the stacked layout |
| `addTextField(hint, text, inputType)` | Adds a text field |
| `setCancelable(Boolean)` | Tap outside or Back closes it (default `false`) |
| `setFont(Typeface?)` / `setTitleFont(Typeface?)` | Custom fonts |
| `setStyle(IOSDialogStyle)` | Change any color, size or spacing |
| `setTheme(@StyleRes Int)` | Theme overlay for this dialog |
| `setAnimation(DialogAnimation)` / `setAnimation(@StyleRes Int)` | Window animation |
| `setBackgroundColor(Int)` / `setBackgroundDrawable(Drawable)` | Card background |
| `setBackgroundBlur(Boolean)` / `setBlurRadius(Float)` / `setDimAmount(Float)` | Backdrop |
| `setLifecycleOwner(LifecycleOwner?)` | Lifecycle to follow |
| `build()` | Returns an `iOSDialog` |

</details>

<details>
<summary><b><code>iOSDialog</code></b></summary>

| Method | Description |
|---|---|
| `show()` / `dismiss()` / `isShowing()` | Show and hide; safe to show again later |
| `setTitle(String?)` / `setSubtitle(String?)` | Change text, even while showing |
| `getInputText(index = 0)` | Text of a field |
| `getInputCount()` | Number of fields |

</details>

<details>
<summary><b><code>IOSActionSheet.Builder</code></b></summary>

| Method | Description |
|---|---|
| `setTitle(CharSequence?)` / `setSubtitle(CharSequence?)` | Header text |
| `addAction(text, destructive, onClick)` | Adds a row |
| `setCancelButton(text, onClick)` | Separate Cancel button at the bottom |
| `setCancelable(Boolean)` | Tap outside or Back closes it (default `true`) |
| `setOnDismissListener(() -> Unit)` | Called when the sheet closes |
| `setStyle` / `setTheme` / `setAnimation` / `setBackground*` / `setBlurRadius` / `setDimAmount` / `setLifecycleOwner` | Same as the alert |
| `create()` / `show()` | Build, or build and show |

</details>

## 🗂️ Project structure

```
iosdialog/src/main/java/io/github/vivekkumar9798/iosdialog
├── alert/         iOSDialog, iOSDialogBuilder
├── actionsheet/   IOSActionSheet
├── style/         IOSDialogStyle, ResolvedStyle
├── theme/         theme attribute helpers
├── effects/       DialogAnimation, blur and backdrop
├── lifecycle/     DialogLifecycleGuard
└── listener/      iOSDialogClickListener
```

The `app` module is a sample app that shows every feature. Open the project in Android Studio and run `app`.

## ❓ FAQ

<details>
<summary><b>Why don't I see the blur?</b></summary>

Background blur needs Android 12 (API 31) or newer, and the phone must allow it: Android turns blur off in battery saver and on some low end devices. When blur is not available, the library dims the background instead, so the dialog still looks right.

</details>

<details>
<summary><b>Why doesn't the dialog close when I tap a button?</b></summary>

That is on purpose, so you can validate input or show an error. Call `dialog.dismiss()` inside the listener.

</details>

<details>
<summary><b>Can I use it from Java?</b></summary>

Yes. The alert builder returns itself, its listener is a single method interface, and methods with default values have Java overloads. For the action sheet, Java lambdas must end with `return Unit.INSTANCE;`.

</details>

## 🤝 Contributing

Issues and pull requests are welcome. For a big change, please open an issue first to talk about it.

1. Fork the repo and create a branch
2. Make your change and run the sample app
3. Open a pull request with a short description and a screenshot or GIF

## 📄 License

```
MIT License · Copyright (c) 2026 vivekkumar9798
```

See [LICENSE](LICENSE) for the full text.

<div align="center">
<br/>

**If VRIOSDialog saves you time, please give it a ⭐**

</div>
