package test.com.presentation_main.favourites

import androidx.core.view.isVisible
import by.kirich1409.viewbindingdelegate.viewBinding
import com.test.core.adapterDelegate.AppAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel
import test.com.core.ui.BaseFragment
import test.com.presentation_main.R
import test.com.presentation_main.adapter.CoursesAdapter
import test.com.presentation_main.databinding.FragmentFavouritesBinding

class FavouritesFragment
    : BaseFragment<FragmentFavouritesBinding, FavouritesStates, FavouritesActions>(R.layout.fragment_favourites) {

    override val binding by viewBinding(FragmentFavouritesBinding::bind)

    override val viewModel by viewModel<FavouritesViewModel>()

    private val adapter by lazy {
        AppAdapter.Builder()
            .add(CoursesAdapter {viewModel.submitAction(FavouritesActions.ToggleItem(it))} )
            .build()
    }

    override fun setupUI() {
        viewModel.submitAction(FavouritesActions.Load)
        with(binding) {
            recyclerView.adapter = adapter
        }
    }

    override fun renderState(state: FavouritesStates) {
        when(state) {
            is FavouritesStates.Loading -> {
                binding.recyclerView.isVisible = false
                binding.progressBar.isVisible = true
            }
            is FavouritesStates.ShowData -> {
                adapter.submitList(state.favourites)
                binding.recyclerView.isVisible = true
                binding.progressBar.isVisible = false
            }
            is FavouritesStates.ShowError -> showErrorDialog(state.message)
        }
    }
}