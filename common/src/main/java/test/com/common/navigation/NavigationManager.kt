package test.com.common.navigation

import kotlinx.coroutines.flow.SharedFlow

interface NavigationManager {
    val events: SharedFlow<FeatureNavigationEvent>
    suspend fun navigate(event: FeatureNavigationEvent)
}