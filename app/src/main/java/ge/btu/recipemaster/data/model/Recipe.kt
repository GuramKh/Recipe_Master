package ge.btu.recipemaster.data.model

/**
 * Domain-level (UI-facing) representation of a recipe.
 * This is what ViewModels and Composables work with — independent
 * from both the Retrofit DTOs and the Room entity.
 */
data class Recipe(
    val id: String,
    val name: String,
    val category: String,
    val area: String,
    val instructions: String,
    val imageUrl: String,
    val ingredients: List<String>,
    val isFavorite: Boolean = false
)
