package com.example.scaffoldapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.scaffoldapp.ui.theme.ScaffoldAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScaffoldAppTheme {
                MyScaffoldScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyScaffoldScreen() {
    // State for managing Snackbar visibility and messages
    val snackbarHostState = remember { SnackbarHostState() }
    // Coroutine scope for launching Snackbar show function
    val scope = rememberCoroutineScope()
    // State to keep track of the selected nav item
    var selectedItem by remember { mutableStateOf("Home") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("App Title") }
            )
        },
        bottomBar = {
            BottomAppBar {
                IconButton(onClick = { selectedItem = "Home" }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Home, contentDescription = "Home")
                }
                IconButton(onClick = { selectedItem = "Settings" }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Settings, contentDescription = "Settings")
                }
                IconButton(onClick = { selectedItem = "Profile" }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Person, contentDescription = "Profile")
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // Launch a coroutine to show the Snackbar
                scope.launch {
                    snackbarHostState.showSnackbar("FAB Clicked!")
                }
            }) {
                Icon(Icons.Filled.Add, "Add Action")
            }
        }
    ) { innerPadding ->
        // Main content area of screen
        Box(
            modifier = Modifier
                .padding(innerPadding) // Apply innerPadding to content root
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Content for $selectedItem")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyScaffoldScreenPreview() {
    ScaffoldAppTheme {
        MyScaffoldScreen()
    }
}
