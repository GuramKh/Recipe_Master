package ge.btu.recipemaster

import android.app.Application
import ge.btu.recipemaster.data.local.AppDatabase
import ge.btu.recipemaster.data.remote.RetrofitInstance
import ge.btu.recipemaster.data.repository.RecipeRepository

class RecipeMasterApp : Application() {

    lateinit var repository: RecipeRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getDatabase(this)
        repository = RecipeRepository(RetrofitInstance.api, database.recipeDao())
    }
}
