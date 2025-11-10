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
    )
