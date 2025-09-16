package com.curko.receptiapp.curko.ui.screens

import android.annotation.SuppressLint
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMedia
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.curko.receptiapp.curko.data.model.Kuhinja
import com.curko.receptiapp.curko.viewmodel.AddEditReceptViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditReceptScreen(
    navController: NavController,
    viewModel: AddEditReceptViewModel,
    receptId: Long? = null
) {
    var naziv by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var odabranaKuhinja by remember { mutableStateOf(Kuhinja.HRVATSKA) }
    var slikaUriStanje by remember { mutableStateOf<Uri?>(null) }
    var datumKreiranja by remember { mutableStateOf<Date?>(null) }

    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        slikaUriStanje = uri
    }

    LaunchedEffect(receptId) {
        if (receptId != null) {
            viewModel.loadRecept(receptId)
        }
    }

    val existingRecept by viewModel.recept.observeAsState()

    LaunchedEffect(existingRecept) {
        existingRecept?.let {
            naziv = it.naziv
            autor = it.autor
            odabranaKuhinja = it.kuhinja
            slikaUriStanje = it.slikaUri?.let { Uri.parse(it) }
            datumKreiranja = it.datumKreiranja
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (receptId == null) "Dodaj Recept" else "Uredi Recept") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Natrag")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.saveRecept(
                            naziv = naziv,
                            autor = autor,
                            kuhinja = odabranaKuhinja,
                            slikaUri = slikaUriStanje?.toString()
                        )
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Filled.Check, contentDescription = "Spremi Recept")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                     containerColor = MaterialTheme.colorScheme.primaryContainer,
                     titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = naziv,
                onValueChange = { naziv = it },
                label = { Text("Naziv Recepta") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = autor,
                onValueChange = { autor = it },
                label = { Text("Autor Recepta") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Kuhinja Dropdown
            var expanded by remember { mutableStateOf(false) }
            Box {
                OutlinedTextField(
                    value = odabranaKuhinja.name,
                    onValueChange = { },
                    label = { Text("Kuhinja") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = true },
                    readOnly = true
                )
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Kuhinja.values().forEach { kuhinja ->
                        DropdownMenuItem(
                            text = { Text(kuhinja.name) },
                            onClick = {
                                odabranaKuhinja = kuhinja
                                expanded = false
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = {
                imagePickerLauncher.launch(
                    PickVisualMedia.Request(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }) {
                Text("Odaberi Sliku")
            }

            slikaUriStanje?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Image(
                    painter = rememberAsyncImagePainter(model = it),
                    contentDescription = "Odabrana Slika",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
            }

            datumKreiranja?.let {
                 Spacer(modifier = Modifier.height(16.dp))
                 Text(
                    text = "Datum kreiranja: ${SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(it)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}