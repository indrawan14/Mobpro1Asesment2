package com.mindrawan008.asses2mopro1.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.mindrawan008.asses2mopro1.R
import com.mindrawan008.asses2mopro1.model.RentalMobil
import com.mindrawan008.asses2mopro1.navigation.Screen
import com.mindrawan008.asses2mopro1.util.SettingsDataStore
import com.mindrawan008.asses2mopro1.util.ViewModelFactory
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {

    val context = LocalContext.current

    val dataStore = SettingsDataStore(context)

    val showList by dataStore.layoutFlow.collectAsState(initial = true)

    val scope = rememberCoroutineScope()

    Scaffold(

        topBar = {

            TopAppBar(

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),

                title = {
                    Text("Badai Rent Car")
                },

                actions = {

                    IconButton(
                        onClick = {

                            scope.launch {
                                dataStore.saveLayout(!showList)
                            }
                        }
                    ) {

                        Icon(
                            painter = painterResource(
                                if (showList)
                                    R.drawable.baseline_grid_view_24
                                else
                                    R.drawable.baseline_view_list_24
                            ),
                            contentDescription = null
                        )
                    }
                }
            )
        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.FormBaru.route)
                }
            ) {
                Icon(Icons.Default.Add, null)
            }
        }

    ) { padding ->

        ScreenContent(
            modifier = Modifier.padding(padding),
            navController = navController,
            showList = showList
        )
    }
}

@Composable
fun ScreenContent(
    modifier: Modifier,
    navController: NavHostController,
    showList: Boolean
) {

    val context = LocalContext.current

    val factory = ViewModelFactory(context)

    val viewModel: MainViewModel =
        viewModel(factory = factory)

    val data by viewModel.data.collectAsState()

    if (data.isEmpty()) {

        Box(
            modifier = modifier.fillMaxSize()
        ) {

            Text(
                text = "Data rental kosong",
                modifier = Modifier.padding(16.dp)
            )
        }

    } else {

        if (showList) {

            LazyColumn(
                modifier = modifier,
                contentPadding = PaddingValues(16.dp)
            ) {

                items(data) {

                    ListItemRental(it) {

                        navController.navigate(
                            Screen.FormUbah.withId(it.id)
                        )
                    }

                    HorizontalDivider()
                }
            }

        } else {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = modifier,
                contentPadding = PaddingValues(8.dp)
            ) {

                items(data) {

                    GridItemRental(it) {

                        navController.navigate(
                            Screen.FormUbah.withId(it.id)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ListItemRental(
    rentalMobil: RentalMobil,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {

        Text(
            rentalMobil.nama,
            fontWeight = FontWeight.Bold
        )

        Text(rentalMobil.unit)

        Text(rentalMobil.tanggalSewa)
    }
}

@Composable
fun GridItemRental(
    rentalMobil: RentalMobil,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onClick() }
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                rentalMobil.nama,
                fontWeight = FontWeight.Bold
            )

            Text(rentalMobil.unit)

            Text(rentalMobil.tanggalSewa)
        }
    }
}