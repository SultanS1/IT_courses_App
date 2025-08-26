package test.com.it_courses.appNavigation

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import test.com.common.navigation.FeatureNavigationEvent
import test.com.common.navigation.NavigationManager

class NavigationManagerImpl: NavigationManager {

    private val _events = MutableSharedFlow<FeatureNavigationEvent>()
    override val events: SharedFlow<FeatureNavigationEvent> = _events

    override suspend fun navigate(event: FeatureNavigationEvent) {
        _events.emit(event)
    }
}