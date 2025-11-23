package co.peanech.android.eshopapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import co.peanech.android.eshopapp.EShopWebView
import co.peanech.android.eshopapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var currentScreen by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Using ic_launcher_foreground as logo
                        Image(
                            painter = painterResource(id = R.mipmap.ic_launcher_foreground),
                            contentDescription = "Logo",
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("EShop App", fontWeight = FontWeight.Bold)
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("notifications") }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                )
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                actions = {
                    // Home
                    IconButton(onClick = { currentScreen = 0 }) {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home",
                            tint = if (currentScreen == 0) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                    // User
                    IconButton(onClick = { currentScreen = 1 }) {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Profile",
                            tint = if (currentScreen == 1) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    
                    FloatingActionButton(
                        onClick = { currentScreen = 2 }, // Cart
                        shape = CircleShape,
                        containerColor = Color(0xFFFF9800), // Orange
                        contentColor = Color.White,
                        elevation = FloatingActionButtonDefaults.elevation(8.dp)
                    ) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                    }

                    Spacer(modifier = Modifier.weight(1f))
                    
                    // Wishlist
                    IconButton(onClick = { currentScreen = 3 }) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = "Wishlist",
                            tint = if (currentScreen == 3) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                    // Settings
                    IconButton(onClick = { currentScreen = 4 }) {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = if (currentScreen == 4) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                0 -> EShopWebView("https://next-ecommerce-beta-mocha.vercel.app/")
                1 -> ProfileScreen()
                2 -> CartScreen()
                3 -> WishlistScreen()
                4 -> SettingsScreen()
            }
        }
    }
}
