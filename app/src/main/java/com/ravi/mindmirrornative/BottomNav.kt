package com.ravi.mindmirrornative

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ravi.mindmirrornative.ui.screens.home.HomeScreen
import com.ravi.mindmirrornative.ui.screens.ProfileScreen
import com.ravi.mindmirrornative.ui.screens.StatsScreen
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

private data class BottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

@Composable
fun RootBottomNav() {
    val containerColor = Color(0xFF12121A)
    val tabs = listOf(
        BottomTab("home_tab", "Home", Icons.Outlined.Home),
        BottomTab("stats_tab", "Stats", Icons.Outlined.Insights),
        BottomTab("profile_tab", "Profile", Icons.Outlined.Person),
    )
    val navController = rememberNavController()
    Scaffold(
        containerColor = Color(0xFF0B0B0F),
        bottomBar = {
            NavigationBar(containerColor = containerColor) {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = backStackEntry?.destination
                tabs.forEach { tab ->
                    val selected = currentDestination.isTopLevelDestinationInHierarchy(tab.route)
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label, fontWeight = FontWeight.Medium) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = navController, startDestination = tabs.first().route, modifier = Modifier.fillMaxSize().padding(padding)) {
            composable("home_tab") { HomeScreen() }
            composable("stats_tab") { StatsScreen() }
            composable("profile_tab") { ProfileScreen() }
        }
    }
}

private fun NavDestination?.isTopLevelDestinationInHierarchy(route: String): Boolean {
    var dest = this
    while (dest != null) {
        if (dest.route == route) return true
        dest = dest.parent
    }
    return false
}
@Preview
@Composable
private fun PreviewBottomNav() {
    MindMirrorNativeTheme { RootBottomNav() }
}


