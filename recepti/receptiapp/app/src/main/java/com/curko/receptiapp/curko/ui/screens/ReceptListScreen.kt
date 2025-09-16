package com.curko.receptiapp.curko.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavController
import com.curko.receptiapp.curko.ui.navigation.ScreenRoutes
import com.curko.receptiapp.curko.viewmodel.ReceptListViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReceptListScreen(
    navController: NavController,
    viewModel: ReceptListViewModel
) {
    val recepti by viewModel.allRecepti.observeAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Moji Recepti") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(ScreenRoutes.AddRecept.route) }) {
                Icon(Icons.Filled.Add, "Dodaj novi recept")
            }
        }
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(recepti) { recept ->
                ReceptItem(
                    recept = recept,
                    onReceptClick = { receptId ->
                        navController.navigate(ScreenRoutes.ReceptDetail.createRoute(receptId))
                    },
                    onEditClick = { receptId ->
                        navController.navigate(ScreenRoutes.EditRecept.createRoute(receptId))
                    },
                    onDeleteClick = {
                        viewModel.delete(it)
                    }
                )
            }
        }
    }
}