package io.github.vivekkumar9798.vriosdialog.constants

object AppText {
    object Buttons {
        const val SHOW_DIALOG = "Show iOS dialog"
        const val SHOW_ACTION_SHEET = "Show action sheet"
        const val SHOW_THEMED_DIALOG = "Show custom theme dialog"
        const val SHOW_MULTI_BUTTON_DIALOG = "Show 3+ buttons dialog"
        const val SHOW_TEXT_INPUT_DIALOG = "Show text input dialog"
        const val SHOW_RENAME_DIALOG = "Show rename dialog"
        const val SHOW_LONG_LABELS_DIALOG = "Show long labels dialog"
        const val SHOW_CUSTOM_EFFECTS_DIALOG = "Show custom animation dialog"
        const val TOGGLE_DARK_MODE = "Toggle dark mode"
    }

    object Common {
        const val CANCEL = "Cancel"
        const val OK = "OK"
    }

    object DeletePhoto {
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
