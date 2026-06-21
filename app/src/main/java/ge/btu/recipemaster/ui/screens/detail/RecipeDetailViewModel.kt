package ge.btu.recipemaster.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ge.btu.recipemaster.data.model.Recipe
import ge.btu.recipemaster.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

data class RecipeDetailUiState(
    val isLoading: Boolean = true,
    val recipe: Recipe? = null,
    val isFavorite: Boolean = false,
    val errorMessage: String? = null
)

class RecipeDetailViewModel(
    private val repository: RecipeRepository,
    private val recipeId: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(RecipeDetailUiState())
    val uiState: StateFlow<RecipeDetailUiState> = _uiState.asStateFlow()

    init {
        loadRecipe()
        repository.isFavorite(recipeId)
            .onEach { fav -> _uiState.value = _uiState.value.copy(isFavorite = fav) }
            .launchIn(viewModelScope)
    }

    private fun loadRecipe() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val recipe = repository.getMealDetail(recipeId)
                _uiState.value = _uiState.value.copy(isLoading = false, recipe = recipe)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "რეცეპტის ჩატვირთვა ვერ მოხერხდა"
                )
            }
        }
    }

    fun toggleFavorite() {
        val recipe = _uiState.value.recipe ?: return
        viewModelScope.launch {
            repository.toggleFavorite(recipe, _uiState.value.isFavorite)
        }
    }
}
