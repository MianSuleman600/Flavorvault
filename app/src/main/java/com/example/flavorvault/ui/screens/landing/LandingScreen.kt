package com.example.flavorvault.ui.screens.landing

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.example.flavorvault.ui.components.RecipeCard
import com.example.flavorvault.ui.navigation.Routes
import com.example.flavorvault.ui.screens.home.HomeViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LandingScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    var showAuthPopup by remember { mutableStateOf(false) }

    val pagedRecipes = viewModel.pagedRecipes.collectAsLazyPagingItems()
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()

    // Show auth popup after 7 seconds if not logged in
    LaunchedEffect(isLoggedIn) {
        if (!isLoggedIn) {
            delay(7000)
            showAuthPopup = true
        }
    }

    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = { Text("FlavorVault", fontWeight = FontWeight.ExtraBold) },
                actions = {
                    IconButton(
                        onClick = { navController.navigate(Routes.PROFILE) }, // FIXED: Use Routes
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                    ) {
                        Icon(Icons.Default.AccountCircle, null, tint = MaterialTheme.colorScheme.primary)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            CustomSearchBar(
                query = searchQuery,
                onQueryChange = {
                    searchQuery = it
                    viewModel.onSearchQueryChanged(it)
                }
            )

            CategoryChips(onCategorySelected = { cat ->
                searchQuery = if (cat == "All") "" else cat
                viewModel.onSearchQueryChanged(if (cat == "All") "a" else cat)
            })

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalItemSpacing = 12.dp
            ) {
                // Initial Load Loading
                if (pagedRecipes.loadState.refresh is LoadState.Loading) {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                }

                // Empty State
                if (pagedRecipes.loadState.refresh is LoadState.NotLoading && pagedRecipes.itemCount == 0) {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        Text(
                            "No recipes found.",
                            modifier = Modifier.fillMaxWidth().padding(top = 32.dp),
                            textAlign = TextAlign.Center,
                            color = Color.Gray
                        )
                    }
                }

                items(
                    count = pagedRecipes.itemCount,
                    key = pagedRecipes.itemKey { it.idMeal }
                ) { index ->
                    val recipe = pagedRecipes[index]
                    recipe?.let {
                        RecipeCard(
                            recipe = it,
                            onClick = {
                                // FIXED: Use the helper function to match Routes.DETAIL
                                navController.navigate(Routes.detail(it.idMeal))
                            }
                        )
                    }
                }

                // Pagination Loading (Bottom)
                if (pagedRecipes.loadState.append is LoadState.Loading) {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(modifier = Modifier.size(32.dp))
                        }
                    }
                }
            }
        }

        if (showAuthPopup) {
            ModalBottomSheet(onDismissRequest = { showAuthPopup = false }) {
                AuthPopupContent(
                    onLoginClick = {
                        showAuthPopup = false
                        navController.navigate(Routes.AUTH) // FIXED: Use Routes
                    },
                    onDismiss = { showAuthPopup = false }
                )
            }
        }
    }
}

@Composable
fun CustomSearchBar(query: String, onQueryChange: (String) -> Unit) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(16.dp)),
        placeholder = { Text("Search recipes...") },
        leadingIcon = { Icon(Icons.Default.Search, null) },
        colors = TextFieldDefaults.colors(
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent
        ),
        singleLine = true
    )
}

@Composable
fun CategoryChips(onCategorySelected: (String) -> Unit) {
    val categories = listOf("All", "Breakfast", "Dessert", "Vegan", "Seafood")
    var selected by remember { mutableStateOf("All") }
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.forEach { cat ->
            FilterChip(
                selected = selected == cat,
                onClick = {
                    selected = cat
                    onCategorySelected(cat)
                },
                label = { Text(cat) }
            )
        }
    }
}

@Composable
fun AuthPopupContent(onLoginClick: () -> Unit, onDismiss: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 48.dp, start = 24.dp, end = 24.dp, top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Unlock Your Vault", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Sign in to save recipes to the cloud.", textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onLoginClick, modifier = Modifier.fillMaxWidth()) { Text("Login / Signup") }
        TextButton(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) {
            Text("Maybe Later", color = Color.Gray)
        }
    }
}