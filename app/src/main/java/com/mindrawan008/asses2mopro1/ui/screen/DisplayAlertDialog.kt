package com.mindrawan008.asses2mopro1.ui.screen

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun DisplayAlertDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit
) {

    AlertDialog(
        onDismissRequest = onDismissRequest,

        title = {
            Text("Konfirmasi")
        },

        text = {
            Text("Hapus data rental ini?")
        },

        confirmButton = {

            TextButton(
                onClick = onConfirmation
            ) {
                Text("Hapus")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismissRequest
            ) {
                Text("Batal")
            }
        }
    )
}