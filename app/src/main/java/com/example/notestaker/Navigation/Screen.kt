package com.example.notestaker

import androidx.annotation.DrawableRes

sealed class Routes(val title: String, val route: String)
{
    object Login : Routes("Login", "Login")
    object SignUp : Routes("SignUp", "SignUp")

    object AddNote : Routes("Add Note", "AddNote") {

        const val NOTE_ID_ARG = "noteId"

        // Single route with optional argument
        val fullRoute = "$route?$NOTE_ID_ARG={$NOTE_ID_ARG}"

        fun buildPath(noteId: Int?): String {
            return if (noteId == null) {
                route
            } else {
                "$route?$NOTE_ID_ARG=$noteId"
            }
        }
    }

    sealed class BottomScreen(val btitle: String, val broute: String, @DrawableRes val icon: Int) : Routes(btitle,broute) {
        object Notes : BottomScreen("Notes" , "Notes", R.drawable.outline_note_alt_24)
        object Favorites : BottomScreen("Favorites", "Favorites",R.drawable.baseline_bookmark_border_24)
//        object Setting : BottomScreen("Setting", "Setting",R.drawable.outline_settings_24)
    }

    sealed class DrawerScreen(val dtitle: String, val droute: String, @DrawableRes val icon: Int) : Routes(dtitle,droute){
        object Profile : DrawerScreen("Profile", "Profile",R.drawable.outline_account_circle_24)
        object Logout : DrawerScreen("Logout", "Logout",R.drawable.outline_logout_24)
        object Help : DrawerScreen("Help", "Help",R.drawable.outline_help_24)
    }
}

val bottomNavigationItems = listOf(
    Routes.BottomScreen.Notes,
    Routes.BottomScreen.Favorites,
//    Routes.BottomScreen.Setting
)

val drawerNavigationItems = listOf(
    Routes.DrawerScreen.Profile,
    Routes.DrawerScreen.Help,
    Routes.DrawerScreen.Logout
)