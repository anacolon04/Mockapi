package org.izv.acm.mockapi.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import org.izv.acm.mockapi.ui.screens.HomeScreen
import org.izv.acm.mockapi.ui.screens.UsersViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AcmUsersApp() {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                scrollBehavior = scrollBehavior,
                title = { Text(text = "Miembros ACM") }
            )
        }
    ) { paddingValues ->
        Surface(modifier = Modifier.fillMaxSize()) {
            val usersViewModel: UsersViewModel = viewModel(factory = UsersViewModel.Factory)
            HomeScreen(
                usersUiState = usersViewModel.usersUiState,
                retryAction = usersViewModel::getUsers,
                contentPadding = paddingValues
            )
        }
    }
}