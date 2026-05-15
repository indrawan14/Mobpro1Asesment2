package com.mindrawan008.asses2mopro1.navigation

const val KEY_ID = "id"

sealed class Screen(val route: String) {

    data object Home : Screen("main")

    data object FormBaru : Screen("detail")

    data object FormUbah : Screen("detail/{$KEY_ID}") {
        fun withId(id: Long): String {
            return "detail/$id"
        }
    }

    data object About : Screen("about")
}