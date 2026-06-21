package ge.btu.recipemaster.ui.util

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * Lightweight manual-DI factory: lets every screen build its ViewModel
 * with whatever constructor arguments it needs (repository, navigation args, etc.)
 * without pulling in a DI framework like Hilt/Koin.
 */
class GenericViewModelFactory<T : ViewModel>(
    private val creator: () -> T
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <U : ViewModel> create(modelClass: Class<U>): U {
        return creator() as U
    }
}
