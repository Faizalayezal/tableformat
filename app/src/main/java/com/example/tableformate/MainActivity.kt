package com.example.tableformate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tableformate.ui.theme.TableformateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TableformateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innarpadding ->
                    MyApp(modifier = Modifier.padding(innarpadding))
                }

            }
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "screenA") {
        composable("screenA") {
            ScreenA(
                { number ->
                    navController.navigate("screenB/$number")
                },
                modifier
            )
        }
        composable(
            "screenB/{number}",
            arguments = listOf(navArgument("number") { type = NavType.IntType })
        ) { backStackEntry ->
            val number = backStackEntry.arguments?.getInt("number") ?: 0
            ScreenB(number,modifier)
        }
    }
}