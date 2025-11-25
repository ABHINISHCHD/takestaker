package com.example.notestaker.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.notestaker.Routes
import com.example.notestaker.ui.theme.screen.Favorite.FavoriteScreen
import com.example.notestaker.ui.theme.screen.Help.HelpScreen
import com.example.notestaker.ui.theme.screen.Authentication.LoginScreen
import com.example.notestaker.ui.theme.screen.Authentication.Signup
import com.example.notestaker.ui.theme.screen.Notes.AddNoteScreen
import com.example.notestaker.ui.theme.screen.Notes.NoteScreen
import com.example.notestaker.ui.theme.screen.Profile.ProfileScreen
import com.example.notestaker.ui.theme.screen.Setting.SettingScreen

@Composable
fun AppNavHost(
    navcontroller: NavHostController,
    startDestination: String
){
    NavHost(navController = navcontroller, startDestination = startDestination){
        composable(Routes.Login.route){
            LoginScreen({ navcontroller.navigate(Routes.SignUp.route) },
                {
                    navcontroller.navigate(Routes.BottomScreen.Notes.broute){
                        popUpTo(Routes.Login.route){
                            inclusive = true
                        }
                    }

                })
        }
        composable(Routes.SignUp.route){
            Signup({ navcontroller.navigate(Routes.Login.route) },
                {
                        navcontroller.navigate(Routes.BottomScreen.Notes.broute){
                            popUpTo(Routes.Login.route){
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
        }
        composable(Routes.BottomScreen.Notes.broute){
            NoteScreen(navController = navcontroller)
        }
        composable(Routes.BottomScreen.Favorites.broute){
            FavoriteScreen(navController = navcontroller)
        }

        composable(Routes.DrawerScreen.Profile.droute) {
            ProfileScreen()
        }
        composable(Routes.DrawerScreen.Help.droute) {
            HelpScreen()
        }
        composable(
            route = Routes.AddNote.fullRoute,
            arguments = listOf(navArgument(Routes.AddNote.NOTE_ID_ARG){
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString(Routes.AddNote.NOTE_ID_ARG)
            AddNoteScreen(navController = navcontroller,noteId = noteId?.toIntOrNull())
        }
    }
}