package com.curko.receptiapp.curko.ui.navigation

sealed class ScreenRoutes(val route: String) {
    object ReceptList : ScreenRoutes("recept_list")
    object AddRecept : ScreenRoutes("add_recept")
    object EditRecept : ScreenRoutes("edit_recept/{receptId}") {
        fun createRoute(receptId: Long) = "edit_recept/$receptId"
    }
    object ReceptDetail : ScreenRoutes("recept_detail/{receptId}") {
        fun createRoute(receptId: Long) = "recept_detail/$receptId"
    }
}