package com.example.questnavigasitugas_189.Navigasi

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.questnavigasitugas_189.ui.Card.CardListt
import com.example.questnavigasitugas_189.ui.ListPeserta.ListPesertaScreen

object Destinations {
    const val LANDING_PAGE = "landing"
    const val LIST_DAFTAR = "list_daftar"
    const val FORMULIR = "formulir"
}

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: String = Destinations.LANDING_PAGE
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        // Rute 1: Landing Page
        composable(Destinations.LANDING_PAGE) {
            CardListt (
                onMasukClicked = {
                    navController.navigate(Destinations.LIST_DAFTAR)
                }
            )
        }

        composable(Destinations.LIST_DAFTAR) {
            ListPesertaScreen (
                onBerandaClicked = {
                    navController.navigate(Destinations.LANDING_PAGE) {
                        popUpTo(Destinations.LANDING_PAGE) { inclusive = true }
                    }
                },
                onFormulirClicked = {
                    navController.navigate(Destinations.FORMULIR)
                }
            )
        }

        composable(Destinations.FORMULIR) {
            Text(
                text = "Formulir Pendaftaran akan ada di sini.",
                modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center)
            )
        }
    }
}