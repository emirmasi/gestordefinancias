package com.practica.gestordefinanzas.ui.screen.mainScreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.practica.gestordefinanzas.ui.screen.Navigation.NavigationComponent

@Composable
fun MainScreen(){
    ///aca vamos a poner el scafold donde va a tener el botoom bar y el topAppbar para poder navegar entre pantallas, estas van a estar en todas las pantallas
    val internalController = rememberNavController()

//    Scaffold(
//        topBar = {},
//        bottomBar = {},
//
//    ) { innerPadding ->
//        NavigationComponent(internalController, innerPadding)
//    }
}