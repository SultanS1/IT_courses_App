package test.com.it_courses.presentation

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import test.com.common.navigation.FeatureNavigationEvent
import test.com.common.navigation.NavigationManager
import test.com.core.ui.BaseActivity
import test.com.it_courses.R
import test.com.it_courses.databinding.ActivityMainBinding

class MainActivity : BaseActivity<ActivityMainBinding>() {

    override val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val navigationManager: NavigationManager by inject()

    override fun setupUI() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                navigationManager.events.collect { event ->
                    when (event) {
                        is FeatureNavigationEvent.OpenFeatureOnboarding ->
                            findNavController(R.id.appFeatureContainer)
                                .navigate(R.id.onboardingFeatureFragment)

                        FeatureNavigationEvent.OpenFeatureAuth ->
                            findNavController(R.id.appFeatureContainer)
                                .navigate(R.id.authFeatureFragment)

                        FeatureNavigationEvent.OpenFeatureMain ->
                            findNavController(R.id.appFeatureContainer)
                                .navigate(R.id.mainFeatureFragment)

                        FeatureNavigationEvent.PopUp ->
                            findNavController(R.id.appFeatureContainer)
                                .popBackStack()
                    }
                }
            }
        }
    }
}