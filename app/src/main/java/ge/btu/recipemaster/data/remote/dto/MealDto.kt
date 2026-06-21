package ge.btu.recipemaster.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Raw response shape from TheMealDB. The API returns up to 20 numbered
 * ingredient/measure fields per meal, so they are flattened here and
 * combined into a clean list via [toIngredientList].
 */
data class MealDto(
    @SerializedName("idMeal") val id: String,
    @SerializedName("strMeal") val name: String?,
    @SerializedName("strCategory") val category: String?,
    @SerializedName("strArea") val area: String?,
    @SerializedName("strInstructions") val instructions: String?,
    @SerializedName("strMealThumb") val imageUrl: String?,
    @SerializedName("strIngredient1") val ingredient1: String?,
    @SerializedName("strIngredient2") val ingredient2: String?,
    @SerializedName("strIngredient3") val ingredient3: String?,
    @SerializedName("strIngredient4") val ingredient4: String?,
    @SerializedName("strIngredient5") val ingredient5: String?,
    @SerializedName("strIngredient6") val ingredient6: String?,
    @SerializedName("strIngredient7") val ingredient7: String?,
    @SerializedName("strIngredient8") val ingredient8: String?,
    @SerializedName("strIngredient9") val ingredient9: String?,
    @SerializedName("strIngredient10") val ingredient10: String?,
    @SerializedName("strIngredient11") val ingredient11: String?,
    @SerializedName("strIngredient12") val ingredient12: String?,
    @SerializedName("strMeasure1") val measure1: String?,
    @SerializedName("strMeasure2") val measure2: String?,
    @SerializedName("strMeasure3") val measure3: String?,
    @SerializedName("strMeasure4") val measure4: String?,
    @SerializedName("strMeasure5") val measure5: String?,
    @SerializedName("strMeasure6") val measure6: String?,
    @SerializedName("strMeasure7") val measure7: String?,
    @SerializedName("strMeasure8") val measure8: String?,
    @SerializedName("strMeasure9") val measure9: String?,
    @SerializedName("strMeasure10") val measure10: String?,
    @SerializedName("strMeasure11") val measure11: String?,
    @SerializedName("strMeasure12") val measure12: String?
) {
    fun toIngredientList(): List<String> {
        val pairs = listOf(
            ingredient1 to measure1, ingredient2 to measure2, ingredient3 to measure3,
            ingredient4 to measure4, ingredient5 to measure5, ingredient6 to measure6,
            ingredient7 to measure7, ingredient8 to measure8, ingredient9 to measure9,
            ingredient10 to measure10, ingredient11 to measure11, ingredient12 to measure12
        )
        return pairs
            .filter { !it.first.isNullOrBlank() }
            .map { (ingredient, measure) ->
                val cleanMeasure = measure?.trim().orEmpty()
                if (cleanMeasure.isBlank()) ingredient!!.trim() else "${ingredient!!.trim()} – $cleanMeasure"
            }
    }
}

data class MealsResponse(
    @SerializedName("meals") val meals: List<MealDto>?
)

data class CategoryDto(
    @SerializedName("idCategory") val id: String,
    @SerializedName("strCategory") val name: String,
    @SerializedName("strCategoryThumb") val thumb: String?,
    @SerializedName("strCategoryDescription") val description: String?
)

data class CategoriesResponse(
    @SerializedName("categories") val categories: List<CategoryDto>?
)
