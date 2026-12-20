package com.mehmetcemerkan.bpr251_odev2_250053439

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.mehmetcemerkan.bpr251_odev2_250053439.ekranlar.DetayEkrani
import com.mehmetcemerkan.bpr251_odev2_250053439.ekranlar.EkleEkrani
import com.mehmetcemerkan.bpr251_odev2_250053439.ekranlar.KitapBulEkrani
import com.mehmetcemerkan.bpr251_odev2_250053439.ekranlar.ListeEkrani

@Composable
fun KitapligimNavHost(
    navController: NavHostController,
    viewModel: KitapViewModel
) {
    NavHost(
        navController = navController,
        startDestination = ListeRota
    ) {
        composable<ListeRota> {
            ListeEkrani(
                viewModel = viewModel,
                onKitapSecildi = { id ->
                    navController.navigate(DetayRota(kitapId = id))
                },
                onEkleTiklandi = {
                    navController.navigate(EkleRota)
                },
                onKitapBulTiklandi = {
                    navController.navigate(KitapBulRota)
                }
            )
        }
        composable<DetayRota> { backStackEntry ->
            val route: DetayRota = backStackEntry.toRoute()
            DetayEkrani(
                kitapId = route.kitapId,
                viewModel = viewModel,
                onGeri = {
                    navController.popBackStack()
                },
                onKitapSilindi = {
                    navController.popBackStack()
                }
            )
        }
        composable<EkleRota> {
            EkleEkrani(
                viewModel = viewModel,
                onGeri = {
                    navController.popBackStack()
                },
                onKitapEklendi = { yeniId ->
                    navController.navigate(DetayRota(kitapId = yeniId)) {
                        popUpTo<ListeRota> { inclusive = false }
                    }
                }
            )
        }
        composable<KitapBulRota> {
            KitapBulEkrani(
                viewModel = viewModel,
                onGeri = {
                    navController.popBackStack()
                }
            )
        }
    }
}
