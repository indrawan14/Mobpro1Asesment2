package com.mindrawan008.asses2mopro1.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.mindrawan008.asses2mopro1.model.RentalMobil
import com.mindrawan008.asses2mopro1.util.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavHostController,
    id: Long? = null
) {

    val context = LocalContext.current

    val factory = ViewModelFactory(context)

    val viewModel: DetailViewModel =
        viewModel(factory = factory)

    var nama by remember { mutableStateOf("") }
    var pemakaian by remember { mutableStateOf("") }
    var referensi by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }
    var tanggalSewa by remember { mutableStateOf("") }
    var waktuSewa by remember { mutableStateOf("") }
    var tujuan by remember { mutableStateOf("") }
    var keterangan by remember { mutableStateOf("") }
    var payment by remember { mutableStateOf("") }
    var pengantaran by remember { mutableStateOf("") }
    var menitipkan by remember { mutableStateOf("") }

    var errorMessage by remember {
        mutableStateOf("")
    }

    var showDialog by remember {
        mutableStateOf(false)
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {

        if (id == null) return@LaunchedEffect

        val data = viewModel.getRentalById(id)
            ?: return@LaunchedEffect

        nama = data.nama
        pemakaian = data.pemakaian
        referensi = data.referensi
        unit = data.unit
        tanggalSewa = data.tanggalSewa
        waktuSewa = data.waktuSewa
        tujuan = data.tujuan
        keterangan = data.keterangan
        payment = data.payment
        pengantaran = data.pengantaran
        menitipkan = data.menitipkan
    }

    Scaffold(

        topBar = {

            TopAppBar(

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },

                title = {

                    Text(
                        if (id == null)
                            "Tambah Rental"
                        else
                            "Ubah Rental"
                    )
                },

                actions = {

                    IconButton(
                        onClick = {

                            if (
                                nama.isBlank() ||
                                pemakaian.isBlank() ||
                                referensi.isBlank() ||
                                unit.isBlank() ||
                                tanggalSewa.isBlank() ||
                                waktuSewa.isBlank() ||
                                tujuan.isBlank() ||
                                keterangan.isBlank() ||
                                payment.isBlank()
                            ) {

                                errorMessage = "error"
                                return@IconButton
                            }

                            errorMessage = ""

                            if (id == null) {

                                viewModel.insert(
                                    nama,
                                    pemakaian,
                                    referensi,
                                    unit,
                                    tanggalSewa,
                                    waktuSewa,
                                    tujuan,
                                    keterangan,
                                    payment,
                                    pengantaran,
                                    menitipkan
                                )

                            } else {

                                viewModel.update(
                                    id,
                                    nama,
                                    pemakaian,
                                    referensi,
                                    unit,
                                    tanggalSewa,
                                    waktuSewa,
                                    tujuan,
                                    keterangan,
                                    payment,
                                    pengantaran,
                                    menitipkan
                                )
                            }

                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            Icons.Outlined.Check,
                            contentDescription = null
                        )
                    }

                    if (id != null) {

                        Box {

                            IconButton(
                                onClick = {
                                    expanded = true
                                }
                            ) {

                                Icon(
                                    Icons.Default.MoreVert,
                                    contentDescription = null
                                )
                            }

                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = {
                                    expanded = false
                                }
                            ) {

                                DropdownMenuItem(
                                    text = {
                                        Text("Hapus")
                                    },

                                    onClick = {

                                        expanded = false

                                        showDialog = true
                                    }
                                )
                            }
                        }
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column {

                if (nama.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Nama wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama") },
                    isError = nama.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (pemakaian.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Pemakaian wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = pemakaian,
                    onValueChange = { pemakaian = it },
                    label = { Text("Pemakaian") },
                    isError = pemakaian.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (referensi.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Referensi wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = referensi,
                    onValueChange = { referensi = it },
                    label = { Text("Referensi") },
                    isError = referensi.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (unit.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Unit wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = unit,
                    onValueChange = { unit = it },
                    label = { Text("Unit") },
                    isError = unit.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (tanggalSewa.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Tanggal sewa wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = tanggalSewa,
                    onValueChange = { tanggalSewa = it },
                    label = { Text("Tanggal Sewa") },
                    isError = tanggalSewa.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (waktuSewa.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Waktu sewa wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = waktuSewa,
                    onValueChange = { waktuSewa = it },
                    label = { Text("Waktu Sewa") },
                    isError = waktuSewa.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (tujuan.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Tujuan wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = tujuan,
                    onValueChange = { tujuan = it },
                    label = { Text("Tujuan") },
                    isError = tujuan.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (keterangan.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Keterangan wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = keterangan,
                    onValueChange = { keterangan = it },
                    label = { Text("Keterangan") },
                    isError = keterangan.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {

                if (payment.isBlank() && errorMessage.isNotEmpty()) {

                    Text(
                        text = "Payment wajib diisi",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = payment,
                    onValueChange = { payment = it },
                    label = { Text("Payment") },
                    isError = payment.isBlank() && errorMessage.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            OutlinedTextField(
                value = pengantaran,
                onValueChange = { pengantaran = it },
                label = { Text("Pengantaran") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = menitipkan,
                onValueChange = { menitipkan = it },
                label = { Text("Menitipkan") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (showDialog && id != null) {

            DisplayAlertDialog(

                onDismissRequest = {
                    showDialog = false
                },

                onConfirmation = {

                    viewModel.delete(
                        RentalMobil(
                            id,
                            nama,
                            pemakaian,
                            referensi,
                            unit,
                            tanggalSewa,
                            waktuSewa,
                            tujuan,
                            keterangan,
                            payment,
                            pengantaran,
                            menitipkan
                        )
                    )

                    navController.popBackStack()
                }
            )
        }
    }
}