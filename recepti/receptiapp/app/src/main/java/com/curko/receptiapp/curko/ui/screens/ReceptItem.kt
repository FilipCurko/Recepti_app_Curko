package com.curko.receptiapp.curko.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.curko.receptiapp.curko.data.model.Recept
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ReceptItem(
    recept: Recept,
    onReceptClick: (Long) -> Unit,
    onEditClick: (Long) -> Unit,
    onDeleteClick: (Recept) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
            .clickable { onReceptClick(recept.id) },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = recept.naziv, style = MaterialTheme.typography.titleMedium)
                Text(text = "Autor: ${recept.autor}", style = MaterialTheme.typography.bodySmall)
                Text(text = "Kuhinja: ${recept.kuhinja.name}", style = MaterialTheme.typography.bodySmall)
                Text(
                    text = "Datum: ${SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(recept.datumKreiranja)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row {
                IconButton(onClick = { onEditClick(recept.id) }) {
                    Icon(Icons.Filled.Edit, contentDescription = "Uredi recept")
                }
                IconButton(onClick = { onDeleteClick(recept) }) {
                    Icon(Icons.Filled.Delete, contentDescription = "Obriši recept", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}