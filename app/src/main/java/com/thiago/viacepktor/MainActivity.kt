package com.thiago.viacepktor

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.thiago.viacepktor.ui.theme.ViaCepKtorTheme
import com.thiago.viacepktor.view.BuscarCep
import com.thiago.viacepktor.viewmodel.BuscarCepViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController: NavHostController = rememberNavController()
            val viewModel: BuscarCepViewModel = hiltViewModel()
            NavHost(
                navController = navController,
                startDestination = "buscarCep"
            ) {
                composable("buscarCep") {
                    BuscarCep(navController = navController, viewModel = viewModel)
                }

            }
        }
    }
}

