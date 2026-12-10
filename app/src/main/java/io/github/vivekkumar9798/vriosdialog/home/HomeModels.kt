package io.github.vivekkumar9798.vriosdialog.home

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes

data class HomeSection(val title: String, val rows: List<HomeRow>)

sealed interface HomeRow {
    val title: String
    val subtitle: String
    @get:DrawableRes val icon: Int
    @get:ColorRes val tileColor: Int

    data class Action(
        override val title: String,
        override val subtitle: String,
        @DrawableRes override val icon: Int,
        @ColorRes override val tileColor: Int,
        val onClick: () -> Unit,
    ) : HomeRow

    data class Toggle(
        override val title: String,
        override val subtitle: String,
        @DrawableRes override val icon: Int,
        @ColorRes override val tileColor: Int,
        val checked: Boolean,
        val onToggle: (Boolean) -> Unit,
    ) : HomeRow
}
