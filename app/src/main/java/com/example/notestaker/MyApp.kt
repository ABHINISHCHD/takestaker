package com.example.notestaker

import android.annotation.SuppressLint
import android.app.Application
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Scaffold
import androidx.compose.material.ScaffoldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.notestaker.Navigation.AppNavHost
import com.example.notestaker.ui.theme.screen.drawer.DrawerViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun App(innerPadding: PaddingValues,isLoggedIn: Boolean){

    val scaffoldState: ScaffoldState = rememberScaffoldState()
    val scope: CoroutineScope = rememberCoroutineScope()
    val navController = rememberNavController()
    val startDestination = if(isLoggedIn){
        Routes.BottomScreen.Notes.broute
    }else{
        Routes.Login.route
    }
    val drawerViewModel: DrawerViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(
            LocalContext.current.applicationContext as Application
        )
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val authRoutes = listOf(
        Routes.Login.route,
        Routes.SignUp.route
    )

    val shouldShowBars = currentRoute !in authRoutes

    Scaffold(
        scaffoldState = scaffoldState,
        modifier = Modifier.systemBarsPadding(),
        topBar = {
            if(shouldShowBars){
                TopAppBar(title = { Text(text = "Notes Taker") },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                scaffoldState.drawerState.open()
                            }
                        }) {
                            Icon(painter = painterResource(id = R.drawable.baseline_menu_24), contentDescription = "Menu")
                        }
                    }
                )
            }
        },
        bottomBar = {
            if(shouldShowBars){
                bottomBar(navController = navController)
            }
        },
        drawerContent = {
            if(shouldShowBars) {
                drawableContent(navController = navController,onlogout = {
                    drawerViewModel.logout()

                    navController.navigate(Routes.Login.route){
                        popUpTo(Routes.BottomScreen.Notes.broute){
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                    scope.launch {
                        scaffoldState.drawerState.close()
                    }
                })
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navController.navigate(Routes.AddNote.buildPath(null))
            }){
                Icon(painter = painterResource(id = R.drawable.baseline_add_24), contentDescription = "Add")
            }
        }

    ) { innerPadding ->

        AppNavHost(navcontroller = navController, startDestination = startDestination)

    }
}

@Composable
fun bottomBar(navController: NavController){
    BottomNavigation(
        backgroundColor = Color.White
    ){
        bottomNavigationItems.forEach {
            item ->
            BottomNavigationItem(
                icon = { Icon(painter = painterResource(id = item.icon), contentDescription = item.title) },
                label = {Text(text = item.title, fontSize = 12.sp)},
                selectedContentColor = Color.White,
                unselectedContentColor = Color.Gray,
                onClick = {
                    navController.navigate(item.broute)
                },
                selected = false
                )
        }
    }
}


@Composable
fun drawableContent(navController : NavController,onlogout: () -> Unit){
    LazyColumn{
        items(drawerNavigationItems){
            item ->
            DrawerItem(item = item,onlogout = onlogout,navController = navController)
        }
    }
}

@Composable
fun DrawerItem(item: Routes.DrawerScreen,onlogout: () -> Unit,navController: NavController) {
    Row(
        modifier = Modifier
            .padding(start = 16.dp, top = 40.dp)
            .fillMaxWidth()
            .clickable {
                println("=====22222====${item.droute}")
                when (item.droute) {
                    "Logout" -> {
                        onlogout()
                    }
                    "Help"->{
                        navController.navigate(item.droute)
                    }
                    else -> {
                        // Handle other drawer items
                    }
                }
            }
    )
    {
        Icon(painter = painterResource(id = item.icon), contentDescription = item.title)
        Text(text = item.droute, modifier = Modifier.padding(start = 10.dp))
    }
}

