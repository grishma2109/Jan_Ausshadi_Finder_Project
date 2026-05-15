package com.janaushadhi.finder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.janaushadhi.finder.data.MedicineRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JanAushadhiApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JanAushadhiApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                        Text("Jan-Aushadhi", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color(0xFF059669))
                        Text("Finder App", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { /* TODO: Open drawer */ }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: Open feedback */ }) {
                        Icon(Icons.Default.Feedback, contentDescription = "Feedback")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Search") },
                    selected = currentRoute == "search",
                    onClick = { navController.navigate("search") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
                    label = { Text("Locator") },
                    selected = currentRoute == "stores",
                    onClick = { navController.navigate("stores") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) },
                    label = { Text("Tracker") },
                    selected = currentRoute == "reminders",
                    onClick = { navController.navigate("reminders") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.BarChart, contentDescription = null) },
                    label = { Text("Stats") },
                    selected = currentRoute == "savings",
                    onClick = { navController.navigate("savings") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "search",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("search") { MedicineSearchScreen() }
            composable("stores") { Text("Stores Map Coming Soon", modifier = Modifier.padding(16.dp)) }
            composable("reminders") { Text("Reminders Coming Soon", modifier = Modifier.padding(16.dp)) }
            composable("savings") { Text("Stats Coming Soon", modifier = Modifier.padding(16.dp)) }
        }
    }
}

@Composable
fun MedicineSearchScreen() {
    var query by remember { mutableStateOf("") }
    
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search medicine...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text("Common Medicines", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // List of medicines simplified for preview
        MedicineRepository.commonMedicines.filter { 
            it.brandName.contains(query, ignoreCase = true) || it.genericName.contains(query, ignoreCase = true)
        }.forEach { medicine ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = androidx.compose.ui.SpaceBetween
                    ) {
                        Text(medicine.brandName, fontWeight = FontWeight.Bold)
                        Text("${medicine.savingsPercentage}% Safe", color = Color(0xFF059669), fontSize = 12.sp)
                    }
                    Text(medicine.genericName, fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}
