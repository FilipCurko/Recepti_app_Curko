package com.curko.receptiapp.curko.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.curko.receptiapp.curko.viewmodel.ReceptDetailViewModel
import java.text.SimpleDateFormat
import java.util.Locale
import com.curko.receptiapp.curko.ui.navigation.ScreenRoutes

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReceptDetailScreen(
    navController: NavController,
    viewModel: ReceptDetailViewModel,
    receptId: Long
) {
    LaunchedEffect(receptId) {
        viewModel.loadRecept(receptId)
    }

    val recept by viewModel.recept.observeAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recept?.naziv ?: "Detalji Recepta") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Natrag")
                    }
                },
                actions = {
                    recept?.let {
                        IconButton(onClick = {
                            navController.navigate(ScreenRoutes.EditRecept.createRoute(it.id))
                        }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Uredi Recept")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        }
    ) { innerPadding ->
        recept?.let { currentRecept ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (!currentRecept.slikaUri.isNullOrEmpty()) {
                    Image(
                        painter = rememberAsyncImagePainter(model = currentRecept.slikaUri),
                        contentDescription = "Slika recepta: ${currentRecept.naziv}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Text("Naziv: ${currentRecept.naziv}", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Autor: ${currentRecept.autor}", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Kuhinja: ${currentRecept.kuhinja.name}", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Datum kreiranja: ${SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(currentRecept.datumKreiranja)}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } ?: run {
            // Optional: Show a loading indicator or a message if recept is null
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                Text("Učitavanje detalja recepta...") // Or CircularProgressIndicator()
            }
        }
    }
}