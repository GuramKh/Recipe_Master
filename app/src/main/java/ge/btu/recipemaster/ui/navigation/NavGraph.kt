package ge.btu.recipemaster.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ge.btu.recipemaster.data.repository.RecipeRepository
import ge.btu.recipemaster.ui.screens.about.AboutScreen
import ge.btu.recipemaster.ui.screens.detail.RecipeDetailScreen
import ge.btu.recipemaster.ui.screens.favorites.FavoritesScreen
import ge.btu.recipemaster.ui.screens.home.HomeScreen

@Composable
fun RecipeNavGraph(
    navController: NavHostController,
    repository: RecipeRepository,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                repository = repository,
                onRecipeClick = { id -> navController.navigate(Screen.Detail.createRoute(id)) }
            )
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                repository = repository,
                onRecipeClick = { id -> navController.navigate(Screen.Detail.createRoute(id)) }
            )
        }
        composable(Screen.About.route) {
            AboutScreen()
        }
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId") ?: return@composable
            RecipeDetailScreen(
                recipeId = recipeId,
                repository = repository,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
