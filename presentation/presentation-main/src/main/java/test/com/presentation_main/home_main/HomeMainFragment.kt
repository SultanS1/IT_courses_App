package test.com.presentation_main.home_main

import androidx.core.view.isVisible
import by.kirich1409.viewbindingdelegate.viewBinding
import com.test.core.adapterDelegate.AppAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel
import test.com.core.ui.BaseFragment
import test.com.presentation_main.R
import test.com.presentation_main.adapter.CoursesAdapter
import test.com.presentation_main.databinding.FragmentHomeMainBinding

class HomeMainFragment
    : BaseFragment<FragmentHomeMainBinding, HomeMainStates, HomeMainActions>(R.layout.fragment_home_main) {

    override val binding by viewBinding(FragmentHomeMainBinding::bind)

    override val viewModel by viewModel<HomeMainViewModel>()

    private val adapter by lazy {
        AppAdapter.Builder()
            .add(CoursesAdapter {viewModel.submitAction(HomeMainActions.SaveCourseInFavourites(it))} )
            .build()
    }

    override fun setupUI() {
        viewModel.submitAction(HomeMainActions.LoadData)
        with(binding) {
            recyclerView.adapter = adapter
            filterButton.setOnClickListener {
                viewModel.submitAction(HomeMainActions.GetSortedData)
            }
        }
    }

    override fun renderState(state: HomeMainStates) {
        when(state) {
            is HomeMainStates.Loading -> {
                binding.recyclerView.isVisible = false
                binding.progressBar.isVisible = true
            }
            is HomeMainStates.ShowData -> {
                adapter.submitList(state.data)
                binding.recyclerView.isVisible = true
                binding.progressBar.isVisible = false
            }
            is HomeMainStates.ShowError -> showErrorDialog(state.message)
        }
    }
}