package test.com.presentation_main

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import by.kirich1409.viewbindingdelegate.viewBinding
import test.com.presentation_main.databinding.FragmentMainFeatureBinding

class MainFeatureFragment: Fragment(R.layout.fragment_main_feature) {

    private val binding by viewBinding(FragmentMainFeatureBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navController =
            (childFragmentManager.findFragmentById(R.id.homeContainer) as NavHostFragment)
                .navController
        val bottomNavigationView = binding.mainBottomNavigation

        bottomNavigationView.setupWithNavController(navController)
    }
}