package com.ravi.mindmirrornative

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.ravi.mindmirrornative.ui.screens.home.HomeScreen
import com.ravi.mindmirrornative.components.EventListItem
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme
import com.ravi.mindmirrornative.ui.theme.BackgroundColors
import com.ravi.mindmirrornative.ui.theme.TextColors
import androidx.navigation.NavDestination.Companion.hierarchy


// --------- Bottom Nav Items ---------
sealed class BottomNavItem(val route: String, val label: String, val icon: ImageVector) {
    object Home : BottomNavItem("home_tab", "Home", Icons.Outlined.Home)
    object Stats : BottomNavItem("stats_tab", "Stats", Icons.Outlined.Insights)
    object Profile : BottomNavItem("profile_tab", "Profile", Icons.Outlined.Person)
}

// --------- Root Composable ---------
@Composable
fun RootBottomNav() {
    val containerColor = BackgroundColors.DarkVariant2
    
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = containerColor,
                contentColor = TextColors.Primary,
                tonalElevation = 0.dp
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                listOf(
                    BottomNavItem.Home,
                    BottomNavItem.Stats,
                    BottomNavItem.Profile
                ).forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentDestination.matchesTopLevelRoute(screen.route),
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        BottomNavGraph(navController = navController, modifier = Modifier.padding(innerPadding))
    }
}

// --------- Nav Graph ---------
@Composable
fun BottomNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier.fillMaxSize()
    ) {
        composable(BottomNavItem.Home.route) { HomeScreen() }
        composable(BottomNavItem.Stats.route) { StatsScreen() }
        composable(BottomNavItem.Profile.route) { ProfileScreen() }
    }
}

// --------- Helper Extension ---------
fun NavDestination?.matchesTopLevelRoute(route: String): Boolean {
    return this?.hierarchy?.any { it.route == route } == true
}

// --------- Placeholder Screens ---------
@Composable
private fun StatsScreen() {
    Surface(color = BackgroundColors.DarkVariant, modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxSize()) {
            Text("Stats", color = TextColors.Primary)
        }
    }
}

@Composable
private fun ProfileScreen() {
    Surface(color = BackgroundColors.DarkVariant, modifier = Modifier.fillMaxSize()) {
        val titles = listOf(
            "Significant Events/Incidents",
            "Doctor Visits",
            "Medication Changes",
            "New Symptoms",
            "Lifestyle Changes",
            "Sleep Issues",
            "Diet Notes"
        ).shuffled().take(5)

        LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(titles) { title ->
                EventListItem(title = title)
            }
        }
    }
}

// --------- Preview ---------
@Preview
@Composable
private fun PreviewBottomNav() {
    MindMirrorNativeTheme { RootBottomNav() }
}
