package ge.btu.recipemaster.ui.screens.favorites

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ge.btu.recipemaster.data.repository.RecipeRepository
import ge.btu.recipemaster.ui.screens.home.EmptyState
import ge.btu.recipemaster.ui.screens.home.RecipeListItem
import ge.btu.recipemaster.ui.util.GenericViewModelFactory

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FavoritesScreen(
    repository: RecipeRepository,
    onRecipeClick: (String) -> Unit
) {
    val viewModel: FavoritesViewModel = viewModel(
        factory = GenericViewModelFactory { FavoritesViewModel(repository) }
    )
    val favorites by viewModel.favorites.collectAsState()

    if (favorites.isEmpty()) {
        EmptyState(
            icon = Icons.Filled.FavoriteBorder,
            message = "ფავორიტი რეცეპტები ჯერ არ გაქვთ დამატებული"
        )
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(favorites, key = { it.id }) { recipe ->
                RecipeListItem(
                    recipe = recipe,
                    onClick = { onRecipeClick(recipe.id) },
                    modifier = Modifier.animateItemPlacement()
                )
            }
        }
    }
}
