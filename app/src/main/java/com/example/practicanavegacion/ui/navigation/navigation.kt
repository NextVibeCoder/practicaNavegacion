package com.example.practicanavegacion.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import androidx.navigation.compose.composable
import com.example.practicanavegacion.ui.screen.Login
import com.example.practicanavegacion.ui.screen.mainscreen


@Composable
fun AppNavigation(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController
        , startDestination = Login)
    {



        //Login
        composable <Login>(
            enterTransition = {fadeIn()},
            exitTransition = {fadeOut()}
        ){
            Login(onLogin = {
                navController.navigate(mainscreen){
                    popUpTo(Login){
                        inclusive = true
                    }
                }
            })
        }
        //home
        composable<mainscreen>(
            enterTransition = {fadeIn()},
            exitTransition = {fadeOut()}
        ){
            mainscreen(onLogout = {
                navController.navigate(Login) {
                    popUpTo(mainscreen) {
                        inclusive = true
                    }
                }
            })
        }
    }

}