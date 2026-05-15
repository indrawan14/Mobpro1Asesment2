package com.mindrawan008.asses2mopro1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mindrawan008.asses2mopro1.navigation.SetupNavGraph
import com.mindrawan008.asses2mopro1.ui.theme.Asses2Mopro1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Asses2Mopro1Theme() {
                SetupNavGraph()
            }
        }
    }
}