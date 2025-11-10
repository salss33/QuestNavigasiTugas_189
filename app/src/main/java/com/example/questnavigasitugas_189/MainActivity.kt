package com.example.questnavigasitugas_189

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.questnavigasitugas_189.ui.Card.CardListt
import com.example.questnavigasitugas_189.ui.FormulirPendaftaran.FormulirData
import com.example.questnavigasitugas_189.ui.FormulirPendaftaran.FormulirPendaftaranScreen
import com.example.questnavigasitugas_189.ui.ListPeserta.ListPesertaScreen
import com.example.questnavigasitugas_189.ui.theme.QuestNavigasiTugas_189Theme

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
            CardListt(
                onMasukClicked = {
                    navController.navigate(Destinations.LIST_DAFTAR)
                }
            )
        }

        // Rute 2: List Daftar Peserta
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
            FormulirPendaftaranScreen (
                onKembaliClicked = {
                    navController.popBackStack()
                },
                onSubmitClicked = { data: FormulirData ->
                    navController.popBackStack()
                    println("Data baru disubmit: ${data.namaLengkap}")
                }
            )
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            QuestNavigasiTugas_189Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppScreen()
                }
            }
        }
    }
}

@Composable
fun AppScreen() {
    val navController = rememberNavController()
    AppNavHost(navController = navController)
}