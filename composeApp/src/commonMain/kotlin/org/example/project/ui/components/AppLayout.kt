package org.example.project.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppLayout(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    content: @Composable () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // Simple responsive check: assume desktop if width > 800dp (not implemented here, defaulting to Permanent for now or Modal based on platform/size)
    // For now, let's use a PermanentNavigationDrawer for Desktop-like experience as default, 
    // but since we want to support mobile, we should use a BoxWithConstraints or just ModalNavigationDrawer with a trigger.
    // Given the "refaca o front da mesma forma" request and the design having a sidebar, 
    // I'll use a Row with a visible sidebar on large screens and a Drawer on small screens.
    
    BoxWithConstraints {
        val isDesktop = maxWidth > 800.dp
        
        if (isDesktop) {
            Row(modifier = Modifier.fillMaxSize()) {
                AppSidebar(
                    currentRoute = currentRoute,
                    onNavigate = onNavigate
                )
                VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Box(modifier = Modifier.weight(1f)) {
                    content()
                }
            }
        } else {
            ModalNavigationDrawer(
                drawerContent = {
                    ModalDrawerSheet {
                        AppSidebar(
                            currentRoute = currentRoute,
                            onNavigate = {
                                onNavigate(it)
                                scope.launch { drawerState.close() }
                            }
                        )
                    }
                },
                drawerState = drawerState
            ) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("AgentBench") },
                            navigationIcon = {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Text("Menu")
                                }
                            }
                        )
                    }
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        content()
                    }
                }
            }
        }
    }
}

@Composable
fun BoxWithConstraints(content: @Composable BoxWithConstraintsScope.() -> Unit) {
    androidx.compose.foundation.layout.BoxWithConstraints(content = content)
}
