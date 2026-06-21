package ge.btu.recipemaster.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Local persistence model (Room). Holds the recipes the user
 * has explicitly saved as favorites, so they stay available offline.
 */
@Entity(tableName = "favorite_recipes")
data class FavoriteRecipeEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val area: String,
    val instructions: String,
    val imageUrl: String,
    val ingredients: String // ingredients joined with "||" as a separator
)
