package com.example.loginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.loginapp.ui.theme.LoginAppTheme
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginAppTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = MyLoginPageRoute::class.simpleName!!,
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable(route = MyLoginPageRoute::class.simpleName!!) {
                            MyLoginPage(innerPadding, navController)
                        }

                        composable(route = SignUpViewRoute::class.simpleName!!) {
                            SignUpView(innerPadding, navController)
                        }

                    }
                }
            }
        }
    }
}
