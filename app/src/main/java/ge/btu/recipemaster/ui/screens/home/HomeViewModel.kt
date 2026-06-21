package ge.btu.recipemaster.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ge.btu.recipemaster.data.model.Recipe
import ge.btu.recipemaster.data.repository.RecipeRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val recipes: List<Recipe> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String = "", // "" means "All" — no category filter applied
    val searchQuery: String = "",
    val errorMessage: String? = null,
    // Bumped only when a fetch actually finishes successfully — used purely
    // to key list-transition animations so they don't fire on every keystroke.
    val resultsVersion: Int = 0
)

private const val SEARCH_DEBOUNCE_MS = 400L

class HomeViewModel(private val repository: RecipeRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val searchQueryFlow = MutableStateFlow("")

    init {
        loadCategories()
        loadAllRecipes()
        observeSearchQuery()
    }

    /**
     * Live search: every keystroke updates [searchQueryFlow] immediately (so the
     * text field itself never lags), but the network call only fires 400ms after
     * the user stops typing, and `collectLatest` cancels any in-flight search if
     * a newer one starts before the previous one finishes. No button needed.
     */
    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        viewModelScope.launch {
            searchQueryFlow
                .debounce(SEARCH_DEBOUNCE_MS)
                .distinctUntilChanged()
                .collectLatest { query ->
                    if (query.isBlank()) {
                        val fallback = _uiState.value.selectedCategory
                        if (fallback.isBlank()) loadAllRecipes() else loadByCategory(fallback)
                    } else {
                        performSearch(query)
                    }
                }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            try {
                val categories = repository.getCategories()
                _uiState.value = _uiState.value.copy(categories = categories)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "კატეგორიების ჩატვირთვა ვერ მოხერხდა"
                )
            }
        }
    }

    /** No filter applied — every recipe TheMealDB has. This is the default start state. */
    fun loadAllRecipes() {
        searchQueryFlow.value = ""
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                selectedCategory = "",
                searchQuery = "",
                errorMessage = null
            )
            try {
                // TheMealDB's search endpoint with an empty "s" returns the full recipe list.
                val recipes = repository.searchMeals("")
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    recipes = recipes,
                    resultsVersion = _uiState.value.resultsVersion + 1
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "რეცეპტების ჩატვირთვა ვერ მოხერხდა. შეამოწმეთ ინტერნეტ კავშირი."
                )
            }
        }
    }

    fun loadByCategory(category: String) {
        // Clear any pending/typed search so a delayed debounce result can't
        // override the category the user just tapped.
        searchQueryFlow.value = ""
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                selectedCategory = category,
                searchQuery = "",
                errorMessage = null
            )
            try {
                val recipes = repository.getMealsByCategory(category)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    recipes = recipes,
                    resultsVersion = _uiState.value.resultsVersion + 1
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "რეცეპტების ჩატვირთვა ვერ მოხერხდა. შეამოწმეთ ინტერნეტ კავშირი."
                )
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        searchQueryFlow.value = query
    }

    fun clearSearch() {
        onSearchQueryChange("")
    }

    private fun performSearch(query: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                selectedCategory = ""
            )
            try {
                val recipes = repository.searchMeals(query)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    recipes = recipes,
                    resultsVersion = _uiState.value.resultsVersion + 1
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "ძიება ვერ შესრულდა. შეამოწმეთ ინტერნეტ კავშირი."
                )
            }
        }
    }
}
