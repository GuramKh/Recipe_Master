package ge.btu.recipemaster.data.remote

import ge.btu.recipemaster.data.remote.dto.CategoriesResponse
import ge.btu.recipemaster.data.remote.dto.MealsResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit contract for TheMealDB free REST API (https://www.themealdb.com/api.php).
 * No API key is required for the public test endpoint used here.
 */
interface MealApiService {

    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String): MealsResponse

    @GET("filter.php")
    suspend fun getMealsByCategory(@Query("c") category: String): MealsResponse

    @GET("lookup.php")
    suspend fun getMealById(@Query("i") id: String): MealsResponse

    @GET("categories.php")
    suspend fun getCategories(): CategoriesResponse

    companion object {
        const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
    }
}
