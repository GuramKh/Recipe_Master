package ge.btu.recipemaster.data.repository

import ge.btu.recipemaster.data.local.FavoriteRecipeEntity
import ge.btu.recipemaster.data.local.RecipeDao
import ge.btu.recipemaster.data.model.Recipe
import ge.btu.recipemaster.data.remote.MealApiService
import ge.btu.recipemaster.data.remote.dto.MealDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Single source of truth for the rest of the app.
 * ViewModels never talk to Retrofit or Room directly — only through here.
 *
 *  - Remote data (Retrofit -> TheMealDB): live recipe search / browsing.
 *  - Local data (Room): the user's saved favorite recipes, available offline.
 */
class RecipeRepository(
    private val api: MealApiService,
    private val dao: RecipeDao
) {

    suspend fun searchMeals(query: String): List<Recipe> {
        val response = api.searchMeals(query)
        return response.meals?.map { it.toDomain() } ?: emptyList()
    }

    suspend fun getMealsByCategory(category: String): List<Recipe> {
        val response = api.getMealsByCategory(category)
        return response.meals?.map { it.toDomain() } ?: emptyList()
    }

    suspend fun getMealDetail(id: String): Recipe? {
        val response = api.getMealById(id)
        return response.meals?.firstOrNull()?.toDomain()
    }

    suspend fun getCategories(): List<String> {
        return api.getCategories().categories?.map { it.name } ?: emptyList()
    }

    fun getFavorites(): Flow<List<Recipe>> {
        return dao.getAllFavorites().map { list -> list.map { it.toDomain() } }
    }

    fun isFavorite(id: String): Flow<Boolean> = dao.isFavorite(id)

    suspend fun toggleFavorite(recipe: Recipe, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.removeFavoriteById(recipe.id)
        } else {
            dao.addFavorite(recipe.toEntity())
        }
    }

    private fun MealDto.toDomain(): Recipe = Recipe(
        id = id,
        name = name.orEmpty(),
        category = category.orEmpty(),
        area = area.orEmpty(),
        instructions = instructions.orEmpty(),
        imageUrl = imageUrl.orEmpty(),
        ingredients = toIngredientList()
    )

    private fun Recipe.toEntity(): FavoriteRecipeEntity = FavoriteRecipeEntity(
        id = id,
        name = name,
        category = category,
        area = area,
        instructions = instructions,
        imageUrl = imageUrl,
        ingredients = ingredients.joinToString("||")
    )

    private fun FavoriteRecipeEntity.toDomain(): Recipe = Recipe(
        id = id,
        name = name,
        category = category,
        area = area,
        instructions = instructions,
        imageUrl = imageUrl,
        ingredients = if (ingredients.isBlank()) emptyList() else ingredients.split("||"),
        isFavorite = true
    )
}
