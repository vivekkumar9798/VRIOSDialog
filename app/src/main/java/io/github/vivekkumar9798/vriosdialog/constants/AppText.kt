package io.github.vivekkumar9798.vriosdialog.constants

object AppText {

    object Home {
        const val TITLE = "VRIOSDialog"
        const val VERSION = "v1.0.0"
        const val TAGLINE = "iOS style dialogs for Android. Tap any row to try it."
        const val FOOTER = "Open source on GitHub\ngithub.com/vivekkumar9798/VRIOSDialog"
    }

    object Sections {
        const val ALERTS = "Alerts"
        const val TEXT_INPUT = "Text input"
        const val ACTION_SHEET = "Action sheet"
        const val CUSTOMIZATION = "Customization"
        const val APPEARANCE = "Appearance"
    }

    object Rows {
        const val BASIC_ALERT = "Basic alert"
        const val BASIC_ALERT_INFO = "Title, message and two buttons"
        const val MULTI_BUTTONS = "3+ buttons"
        const val MULTI_BUTTONS_INFO = "Stacked buttons with a destructive action"
        const val LONG_LABELS = "Long labels"
        const val LONG_LABELS_INFO = "Buttons stack when labels do not fit"
        const val SIGN_IN = "Sign in"
        const val SIGN_IN_INFO = "Username and password fields"
        const val RENAME = "Rename"
        const val RENAME_INFO = "Single field with starting text"
        const val ACTION_SHEET = "Action sheet"
        const val ACTION_SHEET_INFO = "Slides up with actions and Cancel"
        const val CUSTOM_THEME = "Custom theme"
        const val CUSTOM_THEME_INFO = "Brand colors through setTheme()"
        const val CUSTOM_STYLE = "Custom style"
        const val CUSTOM_STYLE_INFO = "Fade, gradient, blur and spacing"
        const val DARK_MODE = "Dark mode"
        const val DARK_MODE_INFO = "Switch the whole app to dark"
    }
    object Common {
        const val CANCEL = "Cancel"
        const val OK = "OK"
    }

    object DeletePhoto {
        const val TITLE = "Delete photo?"
        const val SUBTITLE =
            "This photo will be deleted from all your devices. This cannot be undone."
        const val CONFIRM = "Delete"
        const val DONE = "Photo deleted"
    }

    object ProfilePhoto {
        const val TITLE = "Change profile photo"
        const val SUBTITLE = "Choose where your new photo comes from."
        const val TAKE_PHOTO = "Take Photo"
        const val CHOOSE_FROM_LIBRARY = "Choose from Library"
        const val REMOVE_PHOTO = "Remove Photo"
    }

    object SaveChanges {
        const val TITLE = "Save changes?"
        const val SUBTITLE = "You have unsaved changes to this photo."
        const val SAVE = "Save"
        const val SAVE_AS_COPY = "Save as Copy"
        const val DISCARD = "Discard Changes"
    }

    object SignIn {
        const val TITLE = "Sign in"
        const val SUBTITLE = "Enter your username and password."
        const val USERNAME_HINT = "Username"
        const val PASSWORD_HINT = "Password"
        const val CONFIRM = "Sign In"
        const val SIGNED_IN_AS = "Signed in as %s"
        const val MISSING_FIELDS = "Enter both username and password"
    }

    object Rename {
        const val TITLE = "Rename photo"
        const val SUBTITLE = "Enter a new name for this photo."
        const val HINT = "Photo name"
        const val CURRENT_NAME = "IMG_2041"
        const val CONFIRM = "Save"
        const val RENAMED_TO = "Renamed to %s"
    }

    object LongLabels {
        const val TITLE = "Allow notifications?"
        const val SUBTITLE = "Long button labels stack vertically, like on iOS."
        const val ALLOW = "Allow notifications from this app"
        const val DENY = "Don't allow notifications"
    }

    object CustomEffects {
        const val TITLE = "Custom look"
        const val SUBTITLE = "Fade animation, gradient background and stronger blur."
    }

    object CustomTheme {
        const val TITLE = "Custom theme"
        const val SUBTITLE =
            "This dialog uses its own colors and corner radius through setTheme()."
    }
}
