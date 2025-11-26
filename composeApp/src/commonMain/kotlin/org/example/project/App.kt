package org.example.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.example.project.ui.components.AppLayout
import org.example.project.ui.screens.*
import org.example.project.ui.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    AppTheme {
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route ?: "/"

        AppLayout(
            currentRoute = currentRoute,
            onNavigate = { route ->
                navController.navigate(route) {
                    // Pop up to the start destination of the graph to
                    // avoid building up a large stack of destinations
                    // on the back stack as users select items
                    popUpTo(navController.graph.startDestinationId) {
                        saveState = true
                    }
                    // Avoid multiple copies of the same destination when
                    // reselecting the same item
                    launchSingleTop = true
                    // Restore state when reselecting a previously selected item
                    restoreState = true
                }
            }
        ) {
            NavHost(navController = navController, startDestination = "/") {
                composable("/") { DashboardScreen() }
                composable("/agents") { AgentsScreen() }
                composable("/benchmarks") { BenchmarksScreen() }
                composable("/runs") { RunsScreen() }
                composable("/leaderboard") { LeaderboardScreen() }
                composable("/traces") { TracesScreen() }
                composable("/settings") { SettingsScreen() }
            }
        }
    }
}